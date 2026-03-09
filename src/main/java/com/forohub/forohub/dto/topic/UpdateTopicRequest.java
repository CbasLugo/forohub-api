package com.forohub.forohub.dto.topic;

import com.forohub.forohub.domain.topic.TopicStatus;
import jakarta.validation.constraints.Size;

public record UpdateTopicRequest(

        @Size(max = 200, message = "El título no puede superar 200 caracteres")
        String title,

        String message,

        TopicStatus status
) {
}