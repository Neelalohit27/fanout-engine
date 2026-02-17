package com.lohit.throttling;

public class RateLimiter {

    private final long intervalNanos;
    private long nextAllowedTime = 0;

    public RateLimiter(int permitsPerSecond) {
        this.intervalNanos = 1_000_000_000L / permitsPerSecond;
    }

    public synchronized void acquire() {

        long now = System.nanoTime();

        if (now < nextAllowedTime) {
            long sleepTime = nextAllowedTime - now;
            try {
                Thread.sleep(sleepTime / 1_000_000, (int) (sleepTime % 1_000_000));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        nextAllowedTime = System.nanoTime() + intervalNanos;
    }
}
