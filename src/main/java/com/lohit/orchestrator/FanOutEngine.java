package com.lohit.orchestrator;

import java.util.List;
import java.util.concurrent.BlockingQueue;

import com.lohit.metrics.MetricsRegistry;
import com.lohit.model.DataRecord;
import com.lohit.sink.Sink;

public class FanOutEngine implements Runnable {

    private final BlockingQueue<DataRecord> queue;
    private final List<Sink> sinks;
    private final MetricsRegistry metrics;

    public FanOutEngine(BlockingQueue<DataRecord> queue,
                        List<Sink> sinks,
                        MetricsRegistry metrics) {
        this.queue = queue;
        this.sinks = sinks;
        this.metrics = metrics;
    }

    @Override
    public void run() {
        try {
            while (true) {
                DataRecord record = queue.take();

                // Poison pill to stop workers
                if (record.getFields().isEmpty()) {
                    break;
                }

                process(record);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void process(DataRecord record) {

        for (Sink sink : sinks) {

            int attempts = 0;
            boolean success = false;

            while (attempts < 3 && !success) {

                try {
                    sink.send(record.toString());
                    metrics.incrementProcessed();   // ✅ Track success
                    success = true;

                } catch (Exception e) {

                    attempts++;

                    if (attempts >= 3) {
                        metrics.incrementFailed();   // ✅ Track failure
                        System.err.println(
                                "Permanent failure after 3 attempts: " + e.getMessage()
                        );
                    } else {
                        try {
                            Thread.sleep(100L * attempts); // backoff
                        } catch (InterruptedException ie) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            }
        }
    }
}
