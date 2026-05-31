package br.com.fiap.fireWatch.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AlertaDesmatamentoRequestDTO {

    @NotBlank(message = "O nível de gravidade é obrigatório")
    private String nivelGravidade;

    @NotNull(message = "A área afetada é obrigatória")
    private Double areaAfetadaM2;

    private LocalDateTime dataHoraAlerta;
    private String acaoSugerida;

    @NotNull(message = "O ID do sensor responsável pelo alerta é obrigatório")
    private Long sensorId;
}