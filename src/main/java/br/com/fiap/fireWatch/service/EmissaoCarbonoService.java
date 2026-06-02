package br.com.fiap.fireWatch.service;

import br.com.fiap.fireWatch.dto.request.EmissaoCarbonoRequestDTO;
import br.com.fiap.fireWatch.dto.response.EmissaoCarbonoResponseDTO;
import br.com.fiap.fireWatch.model.EmissaoCarbono;
import br.com.fiap.fireWatch.model.Sensor;
import br.com.fiap.fireWatch.repository.EmissaoCarbonoRepository;
import br.com.fiap.fireWatch.repository.SensorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmissaoCarbonoService {

    @Autowired
    private EmissaoCarbonoRepository repository;

    @Autowired
    private SensorRepository sensorRepository;

    @Autowired
    private ModelMapper modelMapper;

    public EmissaoCarbonoResponseDTO criar(EmissaoCarbonoRequestDTO requestDTO) {
        Sensor sensor = sensorRepository.findById(requestDTO.getSensorId())
                .orElseThrow(() -> new RuntimeException("Sensor não encontrado"));

        EmissaoCarbono emissao = modelMapper.map(requestDTO, EmissaoCarbono.class);
        
        emissao.setId(null); 
        
        emissao.setSensor(sensor);

        EmissaoCarbono salva = repository.save(emissao);
        return modelMapper.map(salva, EmissaoCarbonoResponseDTO.class);
    }

    public List<EmissaoCarbonoResponseDTO> listarTodas() {
        return repository.findAll().stream()
                .map(emissao -> modelMapper.map(emissao, EmissaoCarbonoResponseDTO.class))
                .collect(Collectors.toList());
    }

    public EmissaoCarbonoResponseDTO buscarPorId(Long id) {
        EmissaoCarbono emissao = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emissão não encontrada"));
        return modelMapper.map(emissao, EmissaoCarbonoResponseDTO.class);
    }

    public EmissaoCarbonoResponseDTO atualizar(Long id, EmissaoCarbonoRequestDTO requestDTO) {
        EmissaoCarbono emissao = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emissão não encontrada"));

        Sensor sensor = sensorRepository.findById(requestDTO.getSensorId())
                .orElseThrow(() -> new RuntimeException("Sensor não encontrado"));

        modelMapper.map(requestDTO, emissao);
        
        // Proteção para o método de atualizar
        emissao.setId(id); 
        
        emissao.setSensor(sensor);

        EmissaoCarbono atualizada = repository.save(emissao);
        return modelMapper.map(atualizada, EmissaoCarbonoResponseDTO.class);
    }

    public void deletar(Long id) {
        EmissaoCarbono emissao = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emissão não encontrada"));
        repository.delete(emissao);
    }
}