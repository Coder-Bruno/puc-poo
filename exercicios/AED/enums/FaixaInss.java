package com.bruno.pucgo.exercicios.aed.enums;

import java.math.BigDecimal;
import java.math.RoundingMode;

public enum FaixaInss {
    FAIXA_1(new BigDecimal("1518.00"), new BigDecimal("0.075"), new BigDecimal("0.00")),
    FAIXA_2(new BigDecimal("2793.88"), new BigDecimal("0.09"),  new BigDecimal("22.77")),
    FAIXA_3(new BigDecimal("4190.83"), new BigDecimal("0.12"),  new BigDecimal("106.59")),
    FAIXA_4(new BigDecimal("8157.41"), new BigDecimal("0.14"),  new BigDecimal("190.40"));

    private static final BigDecimal TETO_INSS = new BigDecimal("951.63");

    private final BigDecimal limiteMaximo;
    private final BigDecimal aliquota;
    private final BigDecimal parcelaDeduzir;

    FaixaInss(BigDecimal limiteMaximo, BigDecimal aliquota, BigDecimal parcelaDeduzir) {
        this.limiteMaximo = limiteMaximo;
        this.aliquota = aliquota;
        this.parcelaDeduzir = parcelaDeduzir;
    }

    public static BigDecimal calcular(BigDecimal salarioBruto) {
        if (salarioBruto == null || salarioBruto.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        for (FaixaInss faixa : values()) {
            if (salarioBruto.compareTo(faixa.limiteMaximo) <= 0) {
                return salarioBruto.multiply(faixa.aliquota)
                        .subtract(faixa.parcelaDeduzir)
                        .setScale(2, RoundingMode.HALF_UP);
            }
        }

        return TETO_INSS;
    }
}