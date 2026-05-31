package br.com.fiap.fireWatch.controller;

import br.com.fiap.fireWatch.dto.request.EmissaoCarbonoRequestDTO;
import br.com.fiap.fireWatch.dto.response.EmissaoCarbonoResponseDTO;
import br.com.fiap.fireWatch.service.EmissaoCarbonoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/emissoes")
public class EmissaoCarbonoController {

    @Autowired
    private EmissaoCarbonoService service;

    @PostMapping
    public ResponseEntity<EmissaoCarbonoResponseDTO> criar(@Valid @RequestBody EmissaoCarbonoRequestDTO requestDTO) {
        EmissaoCarbonoResponseDTO response = service.criar(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<EmissaoCarbonoResponseDTO>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmissaoCarbonoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmissaoCarbonoResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody EmissaoCarbonoRequestDTO requestDTO) {
        EmissaoCarbonoResponseDTO response = service.atualizar(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}