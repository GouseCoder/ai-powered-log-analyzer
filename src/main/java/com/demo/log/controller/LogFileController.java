package com.demo.log.controller;

import java.io.IOException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.demo.log.service.LogProcessingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
public class LogFileController {

    private final LogProcessingService processingService;

    @PostMapping("/upload-file")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {

        try {
            String content = new String(file.getBytes());

            String result = processingService.processLargeLogs(content);

            return ResponseEntity.ok(result);

        } catch (IOException e) {
            return ResponseEntity.status(500).body("File processing failed");
        }
    }

}
