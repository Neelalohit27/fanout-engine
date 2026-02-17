package com.lohit.sink;

public interface Sink {

    void send(String payload) throws Exception;
}
