package com.lohit.config;

import java.util.List;

public class AppConfig {

    private EngineConfig engine;
    private List<SinkConfig> sinks;

    public EngineConfig getEngine() {
        return engine;
    }

    public void setEngine(EngineConfig engine) {
        this.engine = engine;
    }

    public List<SinkConfig> getSinks() {
        return sinks;
    }

    public void setSinks(List<SinkConfig> sinks) {
        this.sinks = sinks;
    }
}
