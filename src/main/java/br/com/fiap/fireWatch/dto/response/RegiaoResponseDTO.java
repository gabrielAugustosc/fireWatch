package br.com.fiap.fireWatch.dto.response;

import lombok.Data;

@Data
public class RegiaoResponseDTO {
    private Long id;
    private String nome;
    private String bioma;
    private Double areaMonitoradaKm2;
    private String estado;

   
}