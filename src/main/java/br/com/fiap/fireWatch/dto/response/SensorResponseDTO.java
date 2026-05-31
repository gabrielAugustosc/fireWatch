package br.com.fiap.fireWatch.dto.response;

import lombok.Data;
import java.time.LocalDate;

@Data
public class SensorResponseDTO {
    private Long id;
    private String numeroSerie;
    private String modelo;
    private LocalDate dataInstalacao;
    private Boolean ativo;
    // Opcional: Se quiser que no retorno apareça o ID da região em que ele está
    // private Long regiaoId; 
}