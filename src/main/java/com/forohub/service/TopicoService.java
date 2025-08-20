package com.forohub.service;

import com.forohub.dto.TopicoDTORequest;
import com.forohub.dto.TopicoDTOResponse;
import com.forohub.dto.TopicoUpdateDTO;
import com.forohub.entity.Topico;
import com.forohub.entity.Usuario;
import com.forohub.repository.TopicoRepository;
import com.forohub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public TopicoDTOResponse crearTopico(TopicoDTORequest request) {
        // Validar duplicados
        if (topicoRepository.findByTituloAndMensaje(request.titulo(), request.mensaje()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un tópico con el mismo título y mensaje");
        }

        // Obtener usuario autenticado
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Usuario autor = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Crear tópico
        Topico topico = new Topico(request.titulo(), request.mensaje(), request.curso(), autor);
        Topico topicoGuardado = topicoRepository.save(topico);

        return new TopicoDTOResponse(topicoGuardado);
    }

    @Transactional(readOnly = true)
    public List<TopicoDTOResponse> obtenerTodosLosTopicos() {
        return topicoRepository.findAllOrderByFechaCreacionDesc()
                .stream()
                .map(TopicoDTOResponse::new)
                .toList();
    }

    @Transactional(readOnly = true)
    public TopicoDTOResponse obtenerTopicoPorId(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado con ID: " + id));
        return new TopicoDTOResponse(topico);
    }

    public TopicoDTOResponse actualizarTopico(Long id, TopicoUpdateDTO updateDTO) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado con ID: " + id));

        // Verificar que el usuario autenticado sea el autor
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        if (!topico.getAutor().getEmail().equals(email)) {
            throw new IllegalArgumentException("No tienes permisos para modificar este tópico");
        }

        // Actualizar campos si están presentes
        if (updateDTO.titulo() != null && !updateDTO.titulo().trim().isEmpty()) {
            topico.setTitulo(updateDTO.titulo());
        }
        if (updateDTO.mensaje() != null && !updateDTO.mensaje().trim().isEmpty()) {
            topico.setMensaje(updateDTO.mensaje());
        }
        if (updateDTO.curso() != null && !updateDTO.curso().trim().isEmpty()) {
            topico.setCurso(updateDTO.curso());
        }
        if (updateDTO.status() != null && !updateDTO.status().trim().isEmpty()) {
            topico.setStatus(updateDTO.status());
        }

        Topico topicoActualizado = topicoRepository.save(topico);
        return new TopicoDTOResponse(topicoActualizado);
    }

    public void eliminarTopico(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado con ID: " + id));

        // Verificar que el usuario autenticado sea el autor
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        if (!topico.getAutor().getEmail().equals(email)) {
            throw new IllegalArgumentException("No tienes permisos para eliminar este tópico");
        }

        topicoRepository.delete(topico);
    }

    @Transactional(readOnly = true)
    public List<TopicoDTOResponse> obtenerTopicosPorCurso(String curso) {
        return topicoRepository.findByCursoContainingIgnoreCase(curso)
                .stream()
                .map(TopicoDTOResponse::new)
                .toList();
    }
}