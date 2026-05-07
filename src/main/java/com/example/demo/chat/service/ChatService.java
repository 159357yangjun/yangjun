package com.example.demo.chat.service;

import com.example.demo.chat.entity.Message;
import com.example.demo.chat.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class ChatService {

    private final MessageRepository messageRepository;
    private final RestTemplate restTemplate;

    @Value("${deepseek.api-key}")
    private String apiKey;

    @Value("${deepseek.model}")
    private String model;

    @Value("${deepseek.url}")
    private String url;

    public ChatService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(10000);
        factory.setReadTimeout(60000);
        this.restTemplate = new RestTemplate(factory);
    }

    public Map<String, Message> sendMessage(String userContent) {
        Message userMsg = messageRepository.save(new Message("user", userContent));
        String aiContent = callDeepSeek(userContent);
        Message aiMsg = messageRepository.save(new Message("assistant", aiContent));

        Map<String, Message> result = new LinkedHashMap<>();
        result.put("user", userMsg);
        result.put("assistant", aiMsg);
        return result;
    }

    public List<Message> getHistory() {
        return messageRepository.findAllByOrderByCreatedAtAsc();
    }

    public void deleteMessage(Long id) {
        messageRepository.deleteById(id);
    }

    private String callDeepSeek(String userContent) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> requestBody = new LinkedHashMap<>();
        requestBody.put("model", model);

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "system", "content", "你是一个有用的AI助手，请用中文回答用户的问题。"));
        messages.add(Map.of("role", "user", "content", userContent));
        requestBody.put("messages", messages);
        requestBody.put("stream", false);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);
            Map<String, Object> body = response.getBody();
            if (body != null && body.containsKey("choices")) {
                List<Map<String, Object>> choices = (List<Map<String, Object>>) body.get("choices");
                if (!choices.isEmpty()) {
                    Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                    return (String) message.get("content");
                }
            }
            return "抱歉，AI 返回了空响应。";
        } catch (Exception e) {
            return "调用 AI 接口失败: " + e.getMessage();
        }
    }
}
