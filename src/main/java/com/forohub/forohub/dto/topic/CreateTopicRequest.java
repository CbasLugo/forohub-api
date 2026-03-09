package com.forohub.forohub.dto.topic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTopicRequest(

        @NotBlank(message = "El título es obligatorio")
        @Size(max = 200, message = "El título no puede superar 200 caracteres")
        String title,

        @NotBlank(message = "El mensaje es obligatorio")
        String message,

        @NotBlank(message = "El autor es obligatorio")
        @Size(max = 120, message = "El autor no puede superar 120 caracteres")
        String author
) {
}