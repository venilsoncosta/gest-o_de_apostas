package com.venilson.gestao_apostas.apostas;

import com.venilson.gestao_apostas.dto.ApostaDTO;
import com.venilson.gestao_apostas.esportes.Esporte;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "tb_apostas")
@EqualsAndHashCode(of = "id")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Aposta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Esporte esporte;

    private String mandante;

    private String visitante;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valorApostado;

    @Enumerated(EnumType.STRING)
    private ResultadoAposta resultadoAposta;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal lucroPerda;

    public Aposta(ApostaDTO apostaDTO) {
        this.esporte = apostaDTO.esporte();
        this.mandante = apostaDTO.mandante();
        this.visitante = apostaDTO.visitante();
        this.valorApostado = apostaDTO.valorApostado();
        this.resultadoAposta = apostaDTO.resultadoAposta();
        this.lucroPerda = apostaDTO.lucroPerda();
    }
}
