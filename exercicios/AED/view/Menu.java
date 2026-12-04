package com.bruno.pucgo.exercicios.aed.view;

import com.bruno.pucgo.exercicios.aed.interfaces.Bonificavel;
import com.bruno.pucgo.exercicios.aed.model.Funcionario;
import com.bruno.pucgo.exercicios.aed.model.Gerente;
import com.bruno.pucgo.exercicios.aed.model.Vendedor;
import com.bruno.pucgo.exercicios.aed.service.FolhaPagamento;

import java.math.BigDecimal;
import java.util.Scanner;

public class Menu {

    private final Scanner scanner;
    private final FolhaPagamento folha;

    public Menu(Scanner scanner, FolhaPagamento folha) {
        this.scanner = scanner;
        this.folha = folha;
    }

    public void executar() {
        int opcao = -1;
        while (opcao != 0) {
            exibirOpcoes();
            try {
                opcao = lerInteiro("Opção: ");
                switch (opcao) {
                    case 1: cadastrar(false); break;
                    case 2: cadastrar(true); break;
                    case 3: listar(); break;
                    case 4: registrarVenda(); break;
                    case 5: alterarSalario(); break;
                    case 6: remover(); break;
                    case 7: imprimirHolerite(buscar()); break;
                    case 8: imprimirFolha(); break;
                    case 9: carregarExemplos(); break;
                    case 0: System.out.println("Até logo!"); break;
                    default: System.out.println("Opção inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite um número válido.");
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private void exibirOpcoes() {
        System.out.println("\n===== FOLHA DE PAGAMENTO =====");
        System.out.println("1 - Cadastrar vendedor");
        System.out.println("2 - Cadastrar gerente");
        System.out.println("3 - Listar funcionários");
        System.out.println("4 - Registrar venda");
        System.out.println("5 - Alterar salário base");
        System.out.println("6 - Remover funcionário");
        System.out.println("7 - Gerar holerite");
        System.out.println("8 - Gerar folha completa");
        System.out.println("9 - Carregar dados de exemplo");
        System.out.println("0 - Sair");
    }

    private void cadastrar(boolean gerente) {
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        if (folha.cpfJaCadastrado(cpf)) {
            throw new IllegalArgumentException("CPF já cadastrado.");
        }
        BigDecimal salario = lerDecimal("Salário base: ");

        Funcionario novo = gerente
                ? new Gerente(nome, cpf, salario, lerDecimal("Bônus (%): "))
                : new Vendedor(nome, cpf, salario);
        folha.cadastrar(novo);
        System.out.println("Cadastrado com ID " + novo.getUid());
    }

    private void listar() {
        if (folha.listar().isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
        }
        for (Funcionario f : folha.listar()) {
            System.out.println(f);
        }
    }

    private void carregarExemplos() {
        folha.carregarExemplos();
        System.out.println("Exemplos carregados com sucesso:");
        listar();
    }

    private void registrarVenda() {
        Funcionario f = buscar();
        if (!(f instanceof Vendedor)) {
            throw new IllegalArgumentException(f.getNome() + " não é vendedor.");
        }
        ((Vendedor) f).registrarVendas(lerDecimal("Valor da venda: "));
        System.out.println("Venda registrada.");
    }

    private void alterarSalario() {
        Funcionario f = buscar();
        f.setSalario(lerDecimal("Novo salário: "));
        System.out.println("Salário alterado.");
    }

    private void remover() {
        folha.remover(lerInteiro("ID do funcionário: "));
        System.out.println("Removido.");
    }

    private void imprimirHolerite(Funcionario f) {
        System.out.println("--- Holerite de " + f.getNome() + " (" + f.getCargo() + ") ---");
        System.out.println("Admissão:        " + f.getDataDeAdmissaoFormatada());
        System.out.printf("Salário base:    R$ %10.2f%n", f.getSalario());
        if (f instanceof Bonificavel) {
            Bonificavel b = (Bonificavel) f;
            System.out.printf("%s: R$ %.2f%n", b.getDescricaoBonificacao(), b.calcularBonificacao());
        }
        System.out.printf("Salário bruto:   R$ %10.2f%n", f.calcularSalarioBruto());
        System.out.printf("(-) INSS:        R$ %10.2f%n", f.calcularInss());
        System.out.printf("(-) IRRF:        R$ %10.2f%n", f.calcularIrrf());
        System.out.printf("Salário líquido: R$ %10.2f%n", f.calcularSalarioFinal());
    }

    private void imprimirFolha() {
        for (Funcionario f : folha.listar()) {
            System.out.printf("%-20s %-9s admissão %s | bruto R$ %10.2f | líquido R$ %10.2f%n",
                    f.getNome(), f.getCargo(), f.getDataDeAdmissaoFormatada(),
                    f.calcularSalarioBruto(), f.calcularSalarioFinal());
        }
        System.out.printf("Total líquido da folha: R$ %.2f%n", folha.calcularTotalLiquido());
    }

    private Funcionario buscar() {
        return folha.buscarPorId(lerInteiro("ID do funcionário: "));
    }

    private String lerTexto(String msg) {
        System.out.print(msg);
        return scanner.nextLine().trim();
    }

    private int lerInteiro(String msg) {
        return Integer.parseInt(lerTexto(msg));
    }

    private BigDecimal lerDecimal(String msg) {
        return new BigDecimal(lerTexto(msg).replace(",", "."));
    }
}
