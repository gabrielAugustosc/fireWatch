package br.com.fiap.fireWatch.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EmissaoCarbonoResponseDTO {
    private Long id;
    private Double nivelCo2Ppm;
    private LocalDateTime dataHoraMedicao;
    private Double temperaturaLocal;
    private Double umidadeLocal;
}