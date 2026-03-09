package com.forohub.forohub.dto.topic;

import com.forohub.forohub.domain.topic.Topic;
import com.forohub.forohub.domain.topic.TopicStatus;

import java.time.LocalDateTime;

public record TopicResponse(
        Long id,
        String title,
        String message,
        String author,
        TopicStatus status,
        LocalDateTime createdAt
) {

    public TopicResponse(Topic topic) {
        this(
                topic.getId(),
                topic.getTitle(),
                topic.getMessage(),
                topic.getAuthor(),
                topic.getStatus(),
                topic.getCreatedAt()
        );
    }
}