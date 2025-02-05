package com.king.ai.rest;

import com.king.ai.rest.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
public class ChatController {

    private final ChatService chatService;

    /**
     * Endpoint to handle chat requests.
     *
     * @param prompt the chat prompt received in the request body
     * @return the response from the chat service
     */
    @PostMapping("/chat")
    public ResponseEntity<String> chat(@RequestBody String prompt) {
        log.info("Received chat request with prompt: {}", prompt);
        String chat = chatService.chat(prompt);
        log.info("Chat service response: {}", chat);
        return ResponseEntity.ok(chat);
    }
}
