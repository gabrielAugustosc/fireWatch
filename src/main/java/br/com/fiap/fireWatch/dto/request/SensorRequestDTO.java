package br.com.fiap.fireWatch.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class SensorRequestDTO {

    @NotBlank(message = "O número de série é obrigatório")
    private String numeroSerie;

    @NotBlank(message = "O modelo é obrigatório")
    private String modelo;

    private LocalDate dataInstalacao;
    private Boolean ativo;

    @NotNull(message = "O ID da região é obrigatório para cadastrar um sensor")
    private Long regiaoId;
}