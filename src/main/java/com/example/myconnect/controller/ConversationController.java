package com.example.myconnect.controller;

import com.example.myconnect.auth.dto.MessageHistoryResponse;
import com.example.myconnect.entity.message.Message;
import com.example.myconnect.repository.message.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/conversations")
@RequiredArgsConstructor
public class ConversationController {

    private final MessageRepository messageRepository;

    @GetMapping("/{id}/messages")
    @Transactional(readOnly = true)
    public List<MessageHistoryResponse> getMessages(@PathVariable Long id) {
        List<Message> messages = messageRepository.findByConversationIdOrderBySentAtAsc(id);

        return messages.stream()
                .map(m -> new MessageHistoryResponse(
                        m.getId(),
                        m.getConversation().getId(),
                        m.getSender().getId(),
                        m.getSender().getUsername(),
                        m.getContent(),
                        m.getSentAt()
                ))
                .collect(Collectors.toList());
    }
}