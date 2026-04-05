package com.algopilot.repository;

import com.algopilot.model.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConversationRepository extends JpaRepository<Conversation, String> {
    List<Conversation> findBySessionIdOrderByTimestampAsc(String sessionId);
}
