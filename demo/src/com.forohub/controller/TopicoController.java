package com.foro.foroHub.controller;

import com.foro.foroHub.dto.*;
import com.foro.foroHub.modelo.Topico;
import com.foro.foroHub.modelo.Usuario;
import com.foro.foroHub.repositorio.TopicoRepository;
import com.foro.foroHub.repositorio.UsuarioRepository;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<DatosRespuestaTopico> registrar(@RequestBody @Valid DatosRegistroTopico datos) {
        Usuario autor = usuarioRepository.findByLogin(datos.autor());
        if (autor == null) return ResponseEntity.badRequest().build();

        Topico topico = new Topico(null, datos.titulo(), datos.mensaje(), LocalDateTime.now(), "NO_RESPONDIDO", autor, datos.curso());
        topicoRepository.save(topico);
        return ResponseEntity.ok(new DatosRespuestaTopico(topico));
    }

    @GetMapping
    public ResponseEntity<List<DatosRespuestaTopico>> listar() {
        var lista = topicoRepository.findAll().stream().map(DatosRespuestaTopico::new).toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosRespuestaTopico> detalle(@PathVariable Long id) {
        var topico = topicoRepository.findById(id);
        return topico.map(value -> ResponseEntity.ok(new DatosRespuestaTopico(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DatosRespuestaTopico> actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizarTopico datos) {
        var topico = topicoRepository.findById(id);
        if (topico.isPresent()) {
            Topico t = topico.get();
            t.setTitulo(datos.titulo());
            t.setMensaje(datos.mensaje());
            return ResponseEntity.ok(new DatosRespuestaTopico(t));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (topicoRepository.existsById(id)) {
            topicoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
