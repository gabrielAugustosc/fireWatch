package br.com.fiap.fireWatch.service;

import br.com.fiap.fireWatch.dto.request.SensorRequestDTO;
import br.com.fiap.fireWatch.dto.response.SensorResponseDTO;
import br.com.fiap.fireWatch.model.Regiao;
import br.com.fiap.fireWatch.model.Sensor;
import br.com.fiap.fireWatch.repository.RegiaoRepository;
import br.com.fiap.fireWatch.repository.SensorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SensorService {

    @Autowired
    private SensorRepository repository;

    @Autowired
    private RegiaoRepository regiaoRepository;

    @Autowired
    private ModelMapper modelMapper;

    public SensorResponseDTO criar(SensorRequestDTO requestDTO) {
        // 1. Busca a Região pelo ID que veio no DTO
        Regiao regiao = regiaoRepository.findById(requestDTO.getRegiaoId())
                .orElseThrow(() -> new RuntimeException("Região não encontrada"));

        // 2. Converte o DTO para Entidade
        Sensor sensor = modelMapper.map(requestDTO, Sensor.class);
        
        // 3. Associa a região ao sensor
        sensor.setRegiao(regiao);

        Sensor salvo = repository.save(sensor);
        return modelMapper.map(salvo, SensorResponseDTO.class);
    }

    public List<SensorResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(sensor -> modelMapper.map(sensor, SensorResponseDTO.class))
                .collect(Collectors.toList());
    }

    public SensorResponseDTO buscarPorId(Long id) {
        Sensor sensor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sensor não encontrado"));
        return modelMapper.map(sensor, SensorResponseDTO.class);
    }

    public SensorResponseDTO atualizar(Long id, SensorRequestDTO requestDTO) {
        Sensor sensor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sensor não encontrado"));

        Regiao regiao = regiaoRepository.findById(requestDTO.getRegiaoId())
                .orElseThrow(() -> new RuntimeException("Região não encontrada"));

        modelMapper.map(requestDTO, sensor);
        sensor.setRegiao(regiao); // Garante que a região atualizada seja setada

        Sensor atualizado = repository.save(sensor);
        return modelMapper.map(atualizado, SensorResponseDTO.class);
    }

    public void deletar(Long id) {
        Sensor sensor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sensor não encontrado"));
        repository.delete(sensor);
    }
}