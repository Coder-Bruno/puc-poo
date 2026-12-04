# Sistema de Folha de Pagamento — Mini Relatório

## 1. O que o sistema faz

Sistema em Java, executado no console com um menu interativo, que cadastra funcionários de uma empresa e calcula a folha de pagamento mensal de cada um. O cálculo considera:

- **Salário bruto:** salário base mais a parte variável de cada cargo (comissão para o vendedor, bônus para o gerente);
- **INSS:** calculado por faixas progressivas (enum `FaixaInss`), respeitando o teto;
- **IRRF:** calculado sobre o salário bruto menos o INSS (enum `FaixaIrrf`);
- **Salário líquido:** salário bruto menos os descontos.

Os dados ficam em memória, numa lista, enquanto o programa está aberto.

## 2. Requisitos do sistema

**Funcionais**

| Nº | Requisito | Opção do menu |
|---|---|---|
| RF01 | Cadastrar vendedor (nome, CPF, salário base) | 1 |
| RF02 | Cadastrar gerente (nome, CPF, salário base, % de bônus) | 2 |
| RF03 | Listar os funcionários cadastrados | 3 |
| RF04 | Registrar vendas de um vendedor (acumula o total para a comissão) | 4 |
| RF05 | Alterar o salário base de um funcionário | 5 |
| RF06 | Remover um funcionário | 6 |
| RF07 | Gerar o holerite de um funcionário (bruto, INSS, IRRF, líquido) | 7 |
| RF08 | Gerar a folha completa da empresa, com os totais | 8 |
| RF09 | Carregar dados de exemplo para demonstração | 9 |

**Regras de negócio**

- A comissão do vendedor é progressiva conforme o total vendido: 1% até R$ 2.000, 2% até R$ 4.000, 3% até R$ 6.000, 4% até R$ 8.000 e 5% acima disso.
- O bônus do gerente é um percentual entre 0 e 100 do salário base.
- Não é permitido cadastrar dois funcionários com o mesmo CPF.
- O CPF deve ter 11 dígitos, o nome não pode ser vazio, e o salário e o valor de uma venda devem ser maiores que zero.

## 3. Estrutura do projeto

```
aed/
├── Main.java                 → cria o Scanner, a FolhaPagamento e o Menu e inicia o sistema
├── enums/
│   ├── FaixaInss.java        → tabela progressiva do INSS
│   ├── FaixaIrrf.java        → tabela progressiva do IRRF
│   └── FaixaComissao.java    → faixas de comissão do vendedor
├── interfaces/
│   └── Bonificavel.java      → contrato de quem recebe valor variável
├── model/
│   ├── Funcionario.java      → classe abstrata (superclasse)
│   ├── Vendedor.java         → subclasse: salário + comissão
│   └── Gerente.java          → subclasse: salário + bônus
├── service/
│   └── FolhaPagamento.java   → guarda os funcionários e aplica as regras (CPF único, busca, total)
└── view/
    └── Menu.java             → menu interativo: lê o teclado e imprime os resultados
```

Cada classe tem uma responsabilidade: o `Menu` cuida só do console, a `FolhaPagamento` cuida só dos dados e das regras, e o `Main` apenas liga as duas.

## 4. Onde cada conceito de POO é aplicado

| Conceito | Classes | Como |
|---|---|---|
| **Abstração** | `Funcionario` | É uma classe `abstract` que não pode ser instanciada. Ela define o que todo funcionário tem (nome, CPF, salário, admissão) e declara os métodos abstratos `calcularSalarioBruto()` e `getCargo()`, que cada subclasse implementa. |
| **Encapsulamento** | `Funcionario`, `Vendedor`, `Gerente`, `FolhaPagamento` | Os atributos são `private` e só são acessados por getters e setters. Os setters validam os dados (CPF com 11 dígitos, salário > 0, bônus entre 0 e 100), e `totalVendas` só muda pelo método `registrarVendas()`. A lista de funcionários é `private` dentro da `FolhaPagamento`, e o `Menu` só a acessa pelos métodos `cadastrar()`, `buscarPorId()`, `remover()` e `listar()`, que devolve uma lista somente leitura. |
| **Herança** | `Vendedor extends Funcionario`, `Gerente extends Funcionario` | As subclasses reaproveitam os atributos e os cálculos de INSS, IRRF e salário líquido da superclasse. |
| **Polimorfismo** | `Vendedor`, `Gerente`, `Menu`, `FolhaPagamento` | Cada subclasse sobrescreve (`@Override`) `calcularSalarioBruto()` e `getCargo()` de um jeito diferente. No `Menu` e na `FolhaPagamento`, a folha percorre uma `List<Funcionario>` e chama `f.calcularSalarioBruto()` sem saber o tipo, e o Java executa a versão correta de cada objeto. O `toString()` de `Funcionario` também usa `getCargo()` polimórfico. |
| **Interface** | `Bonificavel`, implementada por `Vendedor` e `Gerente` | Define os métodos `calcularBonificacao()` e `getDescricaoBonificacao()`. O vendedor devolve a comissão e o gerente devolve o bônus. No holerite, `if (f instanceof Bonificavel)` mostra a linha da bonificação de qualquer classe que implemente a interface. |
| **Tratamento de exceções** | `Menu`, `FolhaPagamento`, `Funcionario`, `Vendedor`, `Gerente` | As classes do modelo e a `FolhaPagamento` lançam `IllegalArgumentException` quando um dado é inválido. O `Menu` envolve cada opção do menu em `try/catch`: `NumberFormatException` trata textos digitados no lugar de números, e `IllegalArgumentException` trata dados inválidos, ID não encontrado e CPF duplicado. Assim o programa mostra a mensagem de erro e volta ao menu, sem encerrar. |

## 5. Como executar

1. Abra o projeto no IntelliJ (JDK 8).
2. Execute a classe `com.bruno.pucgo.exercicios.aed.Main`.
3. Use a opção **9** para carregar dados de exemplo, ou cadastre funcionários pelas opções 1 e 2.
4. Use as opções **7** (holerite) e **8** (folha completa) para ver os cálculos.
