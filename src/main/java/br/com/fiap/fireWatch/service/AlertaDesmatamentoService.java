package br.com.fiap.fireWatch.service;

import br.com.fiap.fireWatch.dto.request.AlertaDesmatamentoRequestDTO;
import br.com.fiap.fireWatch.dto.response.AlertaDesmatamentoResponseDTO;
import br.com.fiap.fireWatch.model.AlertaDesmatamento;
import br.com.fiap.fireWatch.model.Sensor;
import br.com.fiap.fireWatch.repository.AlertaDesmatamentoRepository;
import br.com.fiap.fireWatch.repository.SensorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlertaDesmatamentoService {

    @Autowired
    private AlertaDesmatamentoRepository repository;

    @Autowired
    private SensorRepository sensorRepository;

    @Autowired
    private ModelMapper modelMapper;

    public AlertaDesmatamentoResponseDTO criar(AlertaDesmatamentoRequestDTO requestDTO) {
        Sensor sensor = sensorRepository.findById(requestDTO.getSensorId())
                .orElseThrow(() -> new RuntimeException("Sensor não encontrado"));

        AlertaDesmatamento alerta = modelMapper.map(requestDTO, AlertaDesmatamento.class);
        alerta.setId(null); 
        
        alerta.setSensor(sensor);

        AlertaDesmatamento salvo = repository.save(alerta);
        return modelMapper.map(salvo, AlertaDesmatamentoResponseDTO.class);
    }

    public List<AlertaDesmatamentoResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(alerta -> modelMapper.map(alerta, AlertaDesmatamentoResponseDTO.class))
                .collect(Collectors.toList());
    }

    public AlertaDesmatamentoResponseDTO buscarPorId(Long id) {
        AlertaDesmatamento alerta = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alerta não encontrado"));
        return modelMapper.map(alerta, AlertaDesmatamentoResponseDTO.class);
    }

    public AlertaDesmatamentoResponseDTO atualizar(Long id, AlertaDesmatamentoRequestDTO requestDTO) {
        AlertaDesmatamento alerta = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alerta não encontrado"));

        Sensor sensor = sensorRepository.findById(requestDTO.getSensorId())
                .orElseThrow(() -> new RuntimeException("Sensor não encontrado"));

        modelMapper.map(requestDTO, alerta);
        alerta.setId(id); 
        alerta.setSensor(sensor);

        AlertaDesmatamento atualizado = repository.save(alerta);
        return modelMapper.map(atualizado, AlertaDesmatamentoResponseDTO.class);
    }

    public void deletar(Long id) {
        AlertaDesmatamento alerta = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alerta não encontrado"));
        repository.delete(alerta);
    }
}