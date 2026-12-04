package com.bruno.pucgo.exercicios.aed.enums;

import java.math.BigDecimal;

public enum FaixaComissao {

    FAIXA_1(new BigDecimal("2000.00"), new BigDecimal("0.01")),
    FAIXA_2(new BigDecimal("4000.00"), new BigDecimal("0.02")),
    FAIXA_3(new BigDecimal("6000.00"), new BigDecimal("0.03")),
    FAIXA_4(new BigDecimal("4000.00"), new BigDecimal("0.04")),
    FAIXA_5(null, new BigDecimal("0.05"));

    private final BigDecimal limiteMaximo;
    private final BigDecimal aliquota;

    FaixaComissao(BigDecimal limiteMaximo, BigDecimal aliquota){
        this.limiteMaximo = limiteMaximo;
        this.aliquota = aliquota;
    }

    public static BigDecimal obterAliquota(BigDecimal totalVendas){
        if(totalVendas == null || totalVendas.compareTo(BigDecimal.ZERO) <=0){
            return BigDecimal.ZERO;
        }
        for(FaixaComissao faixa : values()){
            if(faixa.limiteMaximo == null || totalVendas.compareTo(faixa.limiteMaximo) <= 0){
                return faixa.aliquota;
            }
        }
        return FAIXA_5.aliquota;
    }
}
