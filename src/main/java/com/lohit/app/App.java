package com.lohit.app;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

import com.lohit.config.AppConfig;
import com.lohit.config.ConfigLoader;
import com.lohit.ingestion.FileStreamReader;
import com.lohit.metrics.MetricsRegistry;
import com.lohit.metrics.MetricsReporter;
import com.lohit.model.DataRecord;
import com.lohit.orchestrator.FanOutEngine;
import com.lohit.sink.ConsoleSink;
import com.lohit.sink.Sink;

public class App {

    public static void main(String[] args) throws Exception {

        // Load config from YAML
        AppConfig config = ConfigLoader.load();

        int queueSize = config.getEngine().getQueueSize();
        int workerCount = config.getEngine().getWorkerCount();
        String inputFile = config.getEngine().getInputFile();

        BlockingQueue<DataRecord> queue =
                new ArrayBlockingQueue<>(queueSize);

        MetricsRegistry metrics = new MetricsRegistry();
        MetricsReporter reporter = new MetricsReporter();
        reporter.start(metrics);

     List<Sink> sinks = config.getSinks().stream()
        .map(sinkConfig ->
                new ConsoleSink(
                        sinkConfig.getName(),
                        sinkConfig.getRateLimit()
                ))
        .collect(java.util.stream.Collectors.toList());


        // Start workers dynamically
        Thread[] workers = new Thread[workerCount];

        for (int i = 0; i < workerCount; i++) {
            workers[i] = Thread.ofVirtual()
                    .start(new FanOutEngine(queue, sinks, metrics));
        }

        FileStreamReader reader = new FileStreamReader();

        reader.stream(inputFile, record -> {
            try {
                queue.put(record);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Poison pills
        for (int i = 0; i < workerCount; i++) {
            queue.put(new DataRecord(Map.of()));
        }

        for (Thread worker : workers) {
            worker.join();
        }

        reporter.stop();

        System.out.println("Processing completed.");
    }
}
