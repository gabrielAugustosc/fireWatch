package br.com.fiap.fireWatch.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AlertaDesmatamentoResponseDTO {
    private Long id;
    private String nivelGravidade;
    private Double areaAfetadaM2;
    private LocalDateTime dataHoraAlerta;
    private String acaoSugerida;
}