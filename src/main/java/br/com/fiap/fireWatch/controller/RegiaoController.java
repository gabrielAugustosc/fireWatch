package br.com.fiap.fireWatch.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.fireWatch.dto.request.RegiaoRequestDTO;
import br.com.fiap.fireWatch.dto.response.RegiaoResponseDTO;
import br.com.fiap.fireWatch.service.RegiaoService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import lombok.Data;

@Data
@RestController
@RequestMapping("/api/v2/regioes")
public class RegiaoController {

    @Autowired
    private RegiaoService service;

    @PostMapping
    public ResponseEntity<RegiaoResponseDTO> criar(@Valid @RequestBody RegiaoRequestDTO requestDTO) {
        RegiaoResponseDTO response = service.criar(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<RegiaoResponseDTO>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegiaoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegiaoResponseDTO> atualizar(@PathVariable Long id,
            @Valid @RequestBody RegiaoRequestDTO requestDTO) {
        RegiaoResponseDTO response = service.atualizar(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build(); // Retorna o status 204
    }
}