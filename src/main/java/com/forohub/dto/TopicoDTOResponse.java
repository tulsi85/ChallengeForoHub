package com.forohub.dto;

import com.forohub.entity.Topico;
import java.time.LocalDateTime;

public record TopicoDTOResponse(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        String status,
        String autorNombre,
        String curso
) {
    public TopicoDTOResponse(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus(),
                topico.getAutor().getNombre(),
                topico.getCurso()
        );
    }
}