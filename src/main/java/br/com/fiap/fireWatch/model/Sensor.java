package br.com.fiap.fireWatch.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "sensores")
public class Sensor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true) // Obrigatório 1
    private String numeroSerie;

    @Column(nullable = false) // Obrigatório 2
    private String modelo;

    private LocalDate dataInstalacao;
    private Boolean ativo;

    @ManyToOne
    @JoinColumn(name = "regiao_id", nullable = false)
    private Regiao regiao;

    @OneToMany(mappedBy = "sensor", cascade = CascadeType.ALL)
    private List<AlertaDesmatamento> alertas;

    @OneToMany(mappedBy = "sensor", cascade = CascadeType.ALL)
    private List<EmissaoCarbono> emissoes;

   
}
