package br.com.fiap.fireWatch.controller;

import br.com.fiap.fireWatch.dto.request.AlertaDesmatamentoRequestDTO;
import br.com.fiap.fireWatch.dto.response.AlertaDesmatamentoResponseDTO;
import br.com.fiap.fireWatch.service.AlertaDesmatamentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/alertas")
public class AlertaDesmatamentoController {

    @Autowired
    private AlertaDesmatamentoService service;

    @PostMapping
    public ResponseEntity<AlertaDesmatamentoResponseDTO> criar(@Valid @RequestBody AlertaDesmatamentoRequestDTO requestDTO) {
        AlertaDesmatamentoResponseDTO response = service.criar(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<AlertaDesmatamentoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlertaDesmatamentoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlertaDesmatamentoResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody AlertaDesmatamentoRequestDTO requestDTO) {
        AlertaDesmatamentoResponseDTO response = service.atualizar(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}