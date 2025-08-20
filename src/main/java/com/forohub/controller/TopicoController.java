
package com.forohub.controller;

import com.forohub.dto.TopicoDTORequest;
import com.forohub.dto.TopicoDTOResponse;
import com.forohub.dto.TopicoUpdateDTO;
import com.forohub.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @PostMapping
    public ResponseEntity<TopicoDTOResponse> crearTopico(@RequestBody @Valid TopicoDTORequest request) {
        TopicoDTOResponse response = topicoService.crearTopico(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TopicoDTOResponse>> obtenerTodosLosTopicos() {
        List<TopicoDTOResponse> topicos = topicoService.obtenerTodosLosTopicos();
        return ResponseEntity.ok(topicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoDTOResponse> obtenerTopicoPorId(@PathVariable Long id) {
        TopicoDTOResponse topico = topicoService.obtenerTopicoPorId(id);
        return ResponseEntity.ok(topico);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoDTOResponse> actualizarTopico(
            @PathVariable Long id,
            @RequestBody @Valid TopicoUpdateDTO updateDTO) {
        TopicoDTOResponse topicoActualizado = topicoService.actualizarTopico(id, updateDTO);
        return ResponseEntity.ok(topicoActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTopico(@PathVariable Long id) {
        topicoService.eliminarTopico(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/curso/{curso}")
    public ResponseEntity<List<TopicoDTOResponse>> obtenerTopicosPorCurso(@PathVariable String curso) {
        List<TopicoDTOResponse> topicos = topicoService.obtenerTopicosPorCurso(curso);
        return ResponseEntity.ok(topicos);
    }
}

