package com.demo.log.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Service;

import com.demo.log.ai.OpenAIService;
import com.demo.log.component.LogChunker;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class LogProcessingService {

    private final LogChunker chunker;
    private final AsyncLogAnalyzer asyncAnalyzer;
    private final OpenAIService openAIService;

    private static final int CHUNK_SIZE = 8000;

    public String processLargeLogs(String logs) {

        // Step 1: Chunk logs
        List<String> chunks = chunker.chunkLogs(logs, CHUNK_SIZE);
        log.info("Total chunks created: {}", chunks.size());

        // Step 2: Async processing
        List<CompletableFuture<String>> futures = new ArrayList<>();

        for (String chunk : chunks) {
            futures.add(asyncAnalyzer.analyzeChunk(chunk));
        }

        // Step 3: Wait for all
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        // Step 4: Collect results
        List<String> partialResults = futures.stream()
                .map(CompletableFuture::join)
                .toList();

        // Step 5: Final aggregation
        return aggregateResults(partialResults);
    }

    private String aggregateResults(List<String> partialResults) {
        String combined = String.join("\n", partialResults);

        return openAIService.analyzeLogs(
                "Combine these summaries into a final root cause analysis:\n" + combined
        );
    }

}
