package com.example.myconnect.repository.message;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.myconnect.entity.message.Message;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByConversationIdOrderBySentAtAsc(Long conversationId);
}