package com.lohit.model;

import java.util.Map;

public class DataRecord {

    private final Map<String, String> fields;

    public DataRecord(Map<String, String> fields) {
        this.fields = fields;
    }

    public Map<String, String> getFields() {
        return fields;
    }

    public String get(String key) {
        return fields.get(key);
    }

    @Override
    public String toString() {
        return fields.toString();
    }
}
