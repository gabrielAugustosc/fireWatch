package br.com.fiap.fireWatch.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.fireWatch.dto.request.RegiaoRequestDTO;
import br.com.fiap.fireWatch.dto.response.RegiaoResponseDTO;
import br.com.fiap.fireWatch.model.Regiao;
import br.com.fiap.fireWatch.repository.RegiaoRepository;

@Service
public class RegiaoService {

    @Autowired
    private RegiaoRepository repository;

    @Autowired
    private ModelMapper modelMapper;

    public RegiaoResponseDTO criar(RegiaoRequestDTO requestDTO) {
        Regiao regiao = modelMapper.map(requestDTO, Regiao.class);
        Regiao salva = repository.save(regiao);
        return modelMapper.map(salva, RegiaoResponseDTO.class);
    }

    public List<RegiaoResponseDTO> listarTodas() {
        return repository.findAll().stream()
                .map(regiao -> modelMapper.map(regiao, RegiaoResponseDTO.class))
                .collect(Collectors.toList());
    }

    public RegiaoResponseDTO buscarPorId(Long id) {
        Regiao regiao = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Região não encontrada"));
        return modelMapper.map(regiao, RegiaoResponseDTO.class);
    }

    public RegiaoResponseDTO atualizar(Long id, RegiaoRequestDTO requestDTO) {
        Regiao regiao = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Região não encontrada"));
        modelMapper.map(requestDTO, regiao);

        Regiao atualizada = repository.save(regiao);
        return modelMapper.map(atualizada, RegiaoResponseDTO.class);
    }

    public void deletar(Long id) {
        Regiao regiao = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Região não encontrada"));
        repository.delete(regiao);
    }

}