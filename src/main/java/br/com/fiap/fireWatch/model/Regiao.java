package br.com.fiap.fireWatch.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "regioes")
public class Regiao {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100) // Obrigatório 1
    private String nome;

    @Column(nullable = false, length = 50) // Obrigatório 2
    private String bioma;

    private Double areaMonitoradaKm2;
    private String estado;

    @OneToMany(mappedBy = "regiao", cascade = CascadeType.ALL)
    private List<Sensor> sensores;
}