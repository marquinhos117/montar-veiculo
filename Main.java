package com.montadora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("monte seu viculos!");
        System.out.println("Escolha o veiculo para montar (carro, caminhao, moto):");
        String escolha = scanner.nextLine().trim().toLowerCase();

        BuilderVeiculo builder;
        if (escolha.equals("carro")) {
            builder = new BuilderCarro();
        } else if (escolha.equals("caminhao")) {
            builder = new BuilderCaminhao();
        } else if (escolha.equals("moto")) {
            builder = new BuilderMoto();
        } else {
            System.out.println("Opcao invalida, padronizando para Carro.");
            builder = new BuilderCarro();
        }

        Diretor diretor = new Diretor(builder);
        diretor.montarVeiculo();

        Veiculo veiculoPronto = builder.getVeiculo();
        System.out.println("\nmontado");
        veiculoPronto.exibirInfo();

        scanner.close();
    }
}
