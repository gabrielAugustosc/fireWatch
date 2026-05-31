package br.com.fiap.fireWatch.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.fiap.fireWatch.model.Regiao;

@Repository
public interface RegiaoRepository extends JpaRepository<Regiao, Long> {
}
