package com.bruno.pucgo.exercicios.aed.model;

import com.bruno.pucgo.exercicios.aed.enums.FaixaComissao;
import com.bruno.pucgo.exercicios.aed.interfaces.Bonificavel;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Vendedor extends Funcionario implements Bonificavel {

    private BigDecimal totalVendas;

    public Vendedor(String nome, String cpf, BigDecimal salario){
        super(nome,salario,cpf);
        this.totalVendas = new BigDecimal("0.00");
    }

    public void registrarVendas (BigDecimal valorVenda){
        if (valorVenda == null || valorVenda.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor da venda deve ser maior que zero.");
        }
        this.totalVendas = this.totalVendas.add(valorVenda);
    }

    public BigDecimal getTotalVendas() {
        return totalVendas;
    }

    private BigDecimal calcularComissao(){
        BigDecimal aliquota = FaixaComissao.obterAliquota(totalVendas);
        return totalVendas.multiply(aliquota).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal calcularBonificacao() {
        return calcularComissao();
    }

    @Override
    public String getDescricaoBonificacao() {
        BigDecimal percentual = FaixaComissao.obterAliquota(totalVendas).multiply(new BigDecimal("100"));
        return "Comissão sobre vendas (" + percentual.stripTrailingZeros().toPlainString() + "%)";
    }

    @Override
    public String getCargo() {
        return "Vendedor";
    }

    @Override
    public BigDecimal calcularSalarioBruto() {
        return getSalario().add(calcularComissao());
    }
}
