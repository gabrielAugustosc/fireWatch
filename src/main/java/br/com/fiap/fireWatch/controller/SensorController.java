package br.com.fiap.fireWatch.controller;

import br.com.fiap.fireWatch.dto.request.SensorRequestDTO;
import br.com.fiap.fireWatch.dto.response.SensorResponseDTO;
import br.com.fiap.fireWatch.service.SensorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/sensores")
public class SensorController {

    @Autowired
    private SensorService service;

    @PostMapping
    public ResponseEntity<SensorResponseDTO> criar(@Valid @RequestBody SensorRequestDTO requestDTO) {
        SensorResponseDTO response = service.criar(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<SensorResponseDTO>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SensorResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SensorResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody SensorRequestDTO requestDTO) {
        SensorResponseDTO response = service.atualizar(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}