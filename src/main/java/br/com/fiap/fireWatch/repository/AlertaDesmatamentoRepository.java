package br.com.fiap.fireWatch.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.fiap.fireWatch.model.AlertaDesmatamento;



@Repository
public interface AlertaDesmatamentoRepository extends JpaRepository<AlertaDesmatamento, Long> {
}
