package com.bruno.pucgo.exercicios.aed.model;
import com.bruno.pucgo.exercicios.aed.enums.FaixaInss;
import com.bruno.pucgo.exercicios.aed.enums.FaixaIrrf;

import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class Funcionario {

    private String nome;
    private String cpf;
    private final LocalDate dataDeAdmissao;
    private final int id;
    private static int proximoId = 1;
    private BigDecimal salario;

    public Funcionario(String nome,BigDecimal salario,String cpf){
        this.nome = nome;
        this.salario = this.salario.add(salario);
        this.id = proximoId++;
        this.cpf = cpf;
        this.dataDeAdmissao = LocalDate.now();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public int getUid() {
        return id;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDataDeAdmissao() {
        return dataDeAdmissao;
    }

    public abstract BigDecimal calcularSalarioBruto();

    public BigDecimal calcularDescontos(){

        BigDecimal salarioBruto = calcularSalarioBruto();

        BigDecimal inss = FaixaInss.calcular(salarioBruto);

        BigDecimal baseIRRF = salarioBruto.subtract(inss);
        BigDecimal irrf = FaixaIrrf.calcular(baseIRRF);

        return inss.add(irrf);
    }

    public BigDecimal calcularSalarioFinal(){
        return calcularSalarioBruto().subtract(calcularDescontos());
    }
}
