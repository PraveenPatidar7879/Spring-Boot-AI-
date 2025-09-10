package com.example.aichatbot.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class OpenAiService {
    @Value("${openai.api-key}")
    private String openAiApiKey;

    @Value("${openai.chat.options.model}")
    private String model;

    @Value("${openai.chat.options.temperature}")
    private double temperature;

    private static final String OPENAI_URL = "https://api.openai.com/v1/chat/completions";

    public String getChatResponse(String userMessage) {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost post = new HttpPost(OPENAI_URL);
            post.setHeader("Authorization", "Bearer " + openAiApiKey);
            post.setHeader("Content-Type", "application/json");

            String body = "{" +
                    "\"model\": \"" + model + "\"," +
                    "\"temperature\": " + temperature + "," +
                    "\"messages\": [{\"role\": \"user\", \"content\": " +
                    "\"" + userMessage.replace("\"", "\\\"") + "\"}]" +
                    "}";
            post.setEntity(new StringEntity(body));

            ClassicHttpResponse response = (ClassicHttpResponse) client.execute(post);
            String json = EntityUtils.toString(response.getEntity());
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(json);
            JsonNode choices = root.path("choices");
            if (choices.isArray() && choices.size() > 0) {
                return choices.get(0).path("message").path("content").asText("");
            } else if (root.has("error")) {
                return "Error from OpenAI: " + root.path("error").path("message").asText("Unknown error");
            } else {
                return "Error: No response from AI. Please check your API key, model, or request.";
            }
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
