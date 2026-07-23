package com.example.myconnect.controller;

import com.example.myconnect.auth.dto.ChatMessageRequest;
import com.example.myconnect.auth.dto.ChatMessageResponse;
import com.example.myconnect.entity.conversation.Conversation;
import com.example.myconnect.entity.message.Message;
import com.example.myconnect.entity.user.User;
import com.example.myconnect.repository.conversation.ConversationRepository;
import com.example.myconnect.repository.message.MessageRepository;
import com.example.myconnect.repository.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat.send")
    public void sendMessage(@Payload ChatMessageRequest request, Authentication authentication) {

        String senderEmail = authentication.getName();
        User sender = userRepository.findByEmail(senderEmail)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        Conversation conversation = conversationRepository.findById(request.getConversationId())
                .orElseThrow(() -> new RuntimeException("Conversation introuvable"));

        Message message = new Message();
        message.setConversation(conversation);
        message.setSender(sender);
        message.setContent(request.getContent());
        messageRepository.save(message);

        ChatMessageResponse response = new ChatMessageResponse(
                message.getId(),
                conversation.getId(),
                sender.getId(),
                sender.getUsername(),
                message.getContent(),
                message.getSentAt()
        );

        User recipient = userRepository.findById(request.getRecipientId())
                .orElseThrow(() -> new RuntimeException("Destinataire introuvable"));

        // Envoie au destinataire
        messagingTemplate.convertAndSendToUser(
                recipient.getEmail(), "/queue/messages", response
        );

        // Renvoie aussi à l'expéditeur (pour qu'il voie son propre message affiché)
        messagingTemplate.convertAndSendToUser(
                sender.getEmail(), "/queue/messages", response
        );
    }
}