package com.example.myconnect.repository.conversation;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.myconnect.entity.conversation.Conversation;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {
}