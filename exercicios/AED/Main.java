package com.bruno.pucgo.exercicios.aed;

import com.bruno.pucgo.exercicios.aed.service.FolhaPagamento;
import com.bruno.pucgo.exercicios.aed.view.Menu;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FolhaPagamento folha = new FolhaPagamento();

        Menu menu = new Menu(scanner, folha);
        menu.executar();

        scanner.close();
    }
}
