package com.bruno.pucgo.exercicios.aed.enums;

import java.math.BigDecimal;
import java.math.RoundingMode;

public enum FaixaIrrf {
    ISENTO(new BigDecimal("2259.20"),  new BigDecimal("0.00"),  new BigDecimal("0.00")),
    FAIXA_1(new BigDecimal("2826.65"), new BigDecimal("0.075"), new BigDecimal("169.44")),
    FAIXA_2(new BigDecimal("3751.05"), new BigDecimal("0.15"),  new BigDecimal("381.44")),
    FAIXA_3(new BigDecimal("4664.68"), new BigDecimal("0.225"), new BigDecimal("662.77")),
    FAIXA_4(null,                      new BigDecimal("0.275"), new BigDecimal("896.00"));

    private final BigDecimal limiteMaximo;
    private final BigDecimal aliquota;
    private final BigDecimal parcelaDeduzir;

    FaixaIrrf(BigDecimal limiteMaximo, BigDecimal aliquota, BigDecimal parcelaDeduzir) {
        this.limiteMaximo = limiteMaximo;
        this.aliquota = aliquota;
        this.parcelaDeduzir = parcelaDeduzir;
    }

    public static BigDecimal calcular(BigDecimal baseCalculo) {
        if (baseCalculo == null || baseCalculo.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        for (FaixaIrrf faixa : values()) {
            if (faixa.limiteMaximo == null || baseCalculo.compareTo(faixa.limiteMaximo) <= 0) {
                return baseCalculo.multiply(faixa.aliquota)
                        .subtract(faixa.parcelaDeduzir)
                        .setScale(2, RoundingMode.HALF_UP);
            }
        }

        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }
}