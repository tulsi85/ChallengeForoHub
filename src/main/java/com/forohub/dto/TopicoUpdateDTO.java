package com.forohub.dto;

import jakarta.validation.constraints.Size;

public record TopicoUpdateDTO(
        @Size(min = 5, max = 200, message = "El título debe tener entre 5 y 200 caracteres")
        String titulo,

        @Size(min = 10, message = "El mensaje debe tener al menos 10 caracteres")
        String mensaje,

        @Size(max = 100, message = "El curso no puede exceder 100 caracteres")
        String curso,

        String status
) {}