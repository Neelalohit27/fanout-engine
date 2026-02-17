package com.lohit.ingestion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import com.lohit.model.DataRecord;

public class FileStreamReader {

    public void stream(String filePath, Consumer<DataRecord> consumer) throws Exception {

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String headerLine = reader.readLine();
            if (headerLine == null) return;

            String[] headers = headerLine.split(",");

            String line;
            while ((line = reader.readLine()) != null) {

                String[] values = line.split(",");
                Map<String, String> map = new HashMap<>();

                for (int i = 0; i < headers.length; i++) {
                    map.put(headers[i].trim(), values[i].trim());
                }

                DataRecord record = new DataRecord(map);

                consumer.accept(record);
            }
        }
    }
}
