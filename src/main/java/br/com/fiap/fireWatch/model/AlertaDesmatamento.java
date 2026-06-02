package br.com.fiap.fireWatch.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "alertas_desmatamento")
public class AlertaDesmatamento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) // Obrigatório 1
    private String nivelGravidade; // Ex: BAIXO, MEDIO, ALTO

    @Column(nullable = false) // Obrigatório 2
    private Double areaAfetadaM2;

    private LocalDateTime dataHoraAlerta;
    private String acaoSugerida;

    @ManyToOne
    @JoinColumn(name = "sensor_id", nullable = false)
    private Sensor sensor;

   
}
