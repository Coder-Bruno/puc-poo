package com.bruno.pucgo.exercicios.aed.model;
import com.bruno.pucgo.exercicios.aed.enums.FaixaInss;
import com.bruno.pucgo.exercicios.aed.enums.FaixaIrrf;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Funcionario {

    private String nome;
    private String cpf;
    private final LocalDate dataDeAdmissao;
    private final int id;
    private static int proximoId = 1;
    private BigDecimal salario;

    public Funcionario(String nome,BigDecimal salario,String cpf){
        setNome(nome);
        setSalario(salario);
        setCpf(cpf);
        this.id = proximoId++;
        this.dataDeAdmissao = LocalDate.now();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        if (salario == null || salario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O salário base deve ser maior que zero.");
        }
        this.salario = salario;
    }

    public int getUid() {
        return id;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        String somenteDigitos = cpf == null ? "" : cpf.replaceAll("\\D", "");
        if (somenteDigitos.length() != 11) {
            throw new IllegalArgumentException("O CPF deve ter 11 dígitos.");
        }
        this.cpf = somenteDigitos;
    }

    public LocalDate getDataDeAdmissao() {
        return dataDeAdmissao;
    }

    public String getDataDeAdmissaoFormatada() {
        return dataDeAdmissao.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public abstract String getCargo();

    public abstract BigDecimal calcularSalarioBruto();

    public BigDecimal calcularInss() {
        return FaixaInss.calcular(calcularSalarioBruto());
    }

    public BigDecimal calcularIrrf() {
        BigDecimal baseIRRF = calcularSalarioBruto().subtract(calcularInss());
        return FaixaIrrf.calcular(baseIRRF);
    }

    public BigDecimal calcularDescontos(){
        return calcularInss().add(calcularIrrf());
    }

    public BigDecimal calcularSalarioFinal(){
        return calcularSalarioBruto().subtract(calcularDescontos());
    }

    @Override
    public String toString() {
        return String.format("[%d] %-10s %-25s CPF: %s  Admissão: %s",
                id, getCargo(), nome, cpf, getDataDeAdmissaoFormatada());
    }
}
