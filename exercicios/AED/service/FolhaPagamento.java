package com.bruno.pucgo.exercicios.aed.service;

import com.bruno.pucgo.exercicios.aed.model.Funcionario;
import com.bruno.pucgo.exercicios.aed.model.Gerente;
import com.bruno.pucgo.exercicios.aed.model.Vendedor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FolhaPagamento {

    private final List<Funcionario> funcionarios = new ArrayList<>();

    public void cadastrar(Funcionario funcionario) {
        if (cpfJaCadastrado(funcionario.getCpf())) {
            throw new IllegalArgumentException("CPF já cadastrado.");
        }
        funcionarios.add(funcionario);
    }

    public boolean cpfJaCadastrado(String cpf) {
        String digitos = cpf.replaceAll("\\D", "");
        for (Funcionario f : funcionarios) {
            if (f.getCpf().equals(digitos)) {
                return true;
            }
        }
        return false;
    }

    public Funcionario buscarPorId(int id) {
        for (Funcionario f : funcionarios) {
            if (f.getUid() == id) {
                return f;
            }
        }
        throw new IllegalArgumentException("Funcionário " + id + " não encontrado.");
    }

    public void remover(int id) {
        funcionarios.remove(buscarPorId(id));
    }

    public List<Funcionario> listar() {
        return Collections.unmodifiableList(funcionarios);
    }

    public BigDecimal calcularTotalLiquido() {
        BigDecimal total = BigDecimal.ZERO;
        for (Funcionario f : funcionarios) {
            total = total.add(f.calcularSalarioFinal());
        }
        return total;
    }

    public void carregarExemplos() {
        if (!funcionarios.isEmpty()) {
            throw new IllegalArgumentException("Os exemplos só podem ser carregados com a lista vazia.");
        }
        Vendedor ana = new Vendedor("Ana Souza", "11144477735", new BigDecimal("2200"));
        ana.registrarVendas(new BigDecimal("5300"));
        cadastrar(ana);
        cadastrar(new Vendedor("Carlos Lima", "22255588846", new BigDecimal("1800")));
        cadastrar(new Gerente("Mariana Alves", "33366699957", new BigDecimal("7500"), new BigDecimal("15")));
    }
}
