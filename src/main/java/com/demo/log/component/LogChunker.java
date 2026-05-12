package com.demo.log.component;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class LogChunker {

    public List<String> chunkLogs(String logs, int maxSize) {
        List<String> chunks = new ArrayList<>();

        for (int i = 0; i < logs.length(); i += maxSize) {
            chunks.add(logs.substring(i, Math.min(i + maxSize, logs.length())));
        }

        return chunks;
    }

}
