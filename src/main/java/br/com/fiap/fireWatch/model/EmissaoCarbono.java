package br.com.fiap.fireWatch.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "emissoes_carbono")
public class EmissaoCarbono {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) // Obrigatório 1
    private Double nivelCo2Ppm; // Partes por milhão

    @Column(nullable = false) // Obrigatório 2
    private LocalDateTime dataHoraMedicao;

    private Double temperaturaLocal;
    private Double umidadeLocal;

    @ManyToOne
    @JoinColumn(name = "sensor_id", nullable = false)
    private Sensor sensor;
}