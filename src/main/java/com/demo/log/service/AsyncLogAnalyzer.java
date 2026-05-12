package com.demo.log.service;

import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.demo.log.ai.OpenAIService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AsyncLogAnalyzer {

    private final OpenAIService openAIService;

    @Async("logExecutor")
    public CompletableFuture<String> analyzeChunk(String chunk) {
        log.info("Analyzing chunk size: {}", chunk.length());

    try {
        // small delay to reduce burst traffic
        Thread.sleep(300);

        String result = openAIService.analyzeLogs(chunk);
        return CompletableFuture.completedFuture(result);

    } catch (Exception e) {
        log.error("Chunk processing failed", e);
        return CompletableFuture.completedFuture("Error processing chunk");
    }
    }

}
