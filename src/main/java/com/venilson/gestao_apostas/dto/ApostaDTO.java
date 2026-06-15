package com.venilson.gestao_apostas.dto;

import com.venilson.gestao_apostas.apostas.ResultadoAposta;
import com.venilson.gestao_apostas.esportes.Esporte;

import java.math.BigDecimal;

public record ApostaDTO(
        Esporte esporte,
        String mandante,
        String visitante,
        BigDecimal valorApostado,
        ResultadoAposta resultadoAposta,
        BigDecimal lucroPerda
) {
}
