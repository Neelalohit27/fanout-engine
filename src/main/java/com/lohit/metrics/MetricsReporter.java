package com.lohit.metrics;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class MetricsReporter {

    private final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor();

    public void start(MetricsRegistry metrics) {

        scheduler.scheduleAtFixedRate(() -> {
            System.out.println("---- METRICS ----");
            System.out.println("Processed: " + metrics.getProcessed());
            System.out.println("Failed: " + metrics.getFailed());
            System.out.println("-----------------");
        }, 5, 5, TimeUnit.SECONDS);
    }

    public void stop() {
        scheduler.shutdown();
    }
}
