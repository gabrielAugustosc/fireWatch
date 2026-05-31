package br.com.fiap.fireWatch.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EmissaoCarbonoRequestDTO {

    @NotNull(message = "O nível de CO2 é obrigatório")
    private Double nivelCo2Ppm;

    @NotNull(message = "A data e hora da medição são obrigatórias")
    private LocalDateTime dataHoraMedicao;

    private Double temperaturaLocal;
    private Double umidadeLocal;

    @NotNull(message = "O ID do sensor responsável pela medição é obrigatório")
    private Long sensorId;
}