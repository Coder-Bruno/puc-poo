package com.bruno.pucgo.exercicios.aed.model;

import com.bruno.pucgo.exercicios.aed.interfaces.Bonificavel;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Gerente extends Funcionario implements Bonificavel {

    private static final BigDecimal CEM = new BigDecimal("100");
    private BigDecimal percentualBonus;

    public Gerente(String nome, String cpf, BigDecimal salario, BigDecimal percentualBonus) {
        super(nome, salario, cpf);
        setPercentualBonus(percentualBonus);
    }

    public BigDecimal getPercentualBonus() {
        return percentualBonus;
    }

    public void setPercentualBonus(BigDecimal percentualBonus) {
        if (percentualBonus == null
                || percentualBonus.compareTo(BigDecimal.ZERO) < 0
                || percentualBonus.compareTo(CEM) > 0) {
            throw new IllegalArgumentException("O percentual de bônus deve estar entre 0 e 100.");
        }
        this.percentualBonus = percentualBonus;
    }

    @Override
    public BigDecimal calcularBonificacao() {
        return getSalario().multiply(percentualBonus)
                .divide(CEM, 2, RoundingMode.HALF_UP);
    }

    @Override
    public String getDescricaoBonificacao() {
        return "Bônus de gestão (" + percentualBonus.stripTrailingZeros().toPlainString() + "% do salário)";
    }

    @Override
    public String getCargo() {
        return "Gerente";
    }

    @Override
    public BigDecimal calcularSalarioBruto() {
        return getSalario().add(calcularBonificacao());
    }
}
