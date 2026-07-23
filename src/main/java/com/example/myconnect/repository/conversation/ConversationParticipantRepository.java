package com.example.myconnect.repository.conversation;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.myconnect.entity.conversation.ConversationParticipant;
import com.example.myconnect.entity.conversation.ConversationParticipantId;

import java.util.List;

public interface ConversationParticipantRepository
        extends JpaRepository<ConversationParticipant, ConversationParticipantId> {

    List<ConversationParticipant> findByUserId(Long userId);
    List<ConversationParticipant> findByConversationId(Long conversationId);
}