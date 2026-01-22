package com.vupico.controller;


import com.vupico.model.AskRequest;
import com.vupico.model.AskResponse;
import com.vupico.service.RagService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ask")
public class AskController {

    private final RagService ragService;
    private final ChatClient chatClient;

    public AskController(RagService ragService, ChatClient.Builder chatClientBuilder) {
        this.ragService = ragService;
        this.chatClient = chatClientBuilder.build();
    }

    @PostMapping
    public ResponseEntity<AskResponse> ask(@RequestBody AskRequest request) {
        if (request.question() == null || request.question().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        String answer = ragService.ask(request.question());
        return ResponseEntity.ok(new AskResponse(answer));
    }
}
