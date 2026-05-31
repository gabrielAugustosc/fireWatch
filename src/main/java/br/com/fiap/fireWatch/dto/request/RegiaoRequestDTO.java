package br.com.fiap.fireWatch.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class RegiaoRequestDTO {
    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @NotBlank(message = "O bioma é obrigatório")
    private String bioma;

    @NotNull
    private Double areaMonitoradaKm2;
    private String estado;

    
}