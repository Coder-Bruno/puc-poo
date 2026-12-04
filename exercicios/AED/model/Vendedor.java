package com.bruno.pucgo.exercicios.aed.model;

import com.bruno.pucgo.exercicios.aed.enums.FaixaComissao;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Vendedor extends Funcionario {

    private BigDecimal totalVendas;

    public Vendedor(String nome, String cpf, BigDecimal salario){
        super(nome,salario,cpf);
        this.totalVendas = new BigDecimal("0.0");
    }

    public void registrarVendas (BigDecimal valorVenda){
        this.totalVendas = this.totalVendas.add(valorVenda);
    }

    private BigDecimal calcularComissao(){
        BigDecimal aliquota = FaixaComissao.obterAliquota(totalVendas);
        return totalVendas.multiply(aliquota).setScale(2, RoundingMode.HALF_UP);
    }


    @Override
    public BigDecimal calcularSalarioBruto() {
        return getSalario().add(calcularComissao());
    }
}
