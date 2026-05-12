package com.demo.log.ai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OpenAIService {

    private final OpenAIClient client;

    public OpenAIService(@Value("${openai.api.key}") String apiKey) {
        this.client = OpenAIOkHttpClient.builder().apiKey(apiKey) .build();
    }

    public String analyzeLogs(String logs) {
        try {

            ResponseCreateParams params = ResponseCreateParams.builder()
                    .model("gpt-4.1-mini")
                    .input(
                        "You are a log analysis expert.\n" +
                        "Analyze logs, find errors, group issues, and suggest root causes:\n" + logs
                    )
                    .build();

            Response response = client.responses().create(params);

            return response.output().toString();

        } catch (Exception e) {
            log.error("OpenAI call failed", e);
            return "Error analyzing logs";
        }
    }

}
