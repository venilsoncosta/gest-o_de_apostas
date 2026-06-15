package com.venilson.gestao_apostas.repositories;

import com.venilson.gestao_apostas.apostas.Aposta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApostaRepository extends JpaRepository<Aposta, Long> {
}
