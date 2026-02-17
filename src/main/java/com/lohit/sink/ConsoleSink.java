package com.lohit.sink;

import java.util.Random;

import com.lohit.throttling.RateLimiter;

public class ConsoleSink implements Sink {

    private final String name;
    private final Random random = new Random();
    private final RateLimiter rateLimiter;

    public ConsoleSink(String name, int permitsPerSecond) {
        this.name = name;
        this.rateLimiter = new RateLimiter(permitsPerSecond);
    }

    @Override
    public void send(String payload) throws Exception {

        rateLimiter.acquire();

        // Simulated failure
        if (random.nextInt(10) < 3) {
            throw new RuntimeException("Simulated failure in " + name);
        }

        System.out.println("[" + name + "] " + payload);
    }
}
