package com.example.myconnect.auth.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChatMessageRequest {
    private Long conversationId;
    private Long recipientId;
    private String content;
}