package com.escada;

import java.util.Scanner;

public class Escada {

    private int numeroDeDegraus;

    public Escada() {

        numeroDeDegraus = montaEscada();

        int numeroDeManeiras = calcularManeiras(numeroDeDegraus);

        System.out.println();
        System.out.println("Para uma escada com " + numeroDeDegraus
                + " degraus, existem " + numeroDeManeiras
                + " maneiras de chegar ao topo.");
    }

    private int calcularManeiras(int n) {

        if (n == 1) {
            return 1;
        }

        if (n == 2) {
            return 2;
        }

        return calcularManeiras(n - 1) + calcularManeiras(n - 2);
    }

    private int montaEscada() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Bem-vindo ao cálculo de maneiras de subir uma escada.");
        System.out.println("Você pode subir 1 ou 2 degraus por vez.");
        System.out.println();

        System.out.println("Digite a quantidade de degraus da escada:");

        int degraus = -1;

        while (!isEntradaValida(degraus)) {

            if (sc.hasNextInt()) {

                degraus = sc.nextInt();

                mensagemEntradaValida(degraus);

            } else {

                System.out.println(
                        "Você digitou uma entrada inválida. "
                                + "Digite um número inteiro maior que 0:"
                );

                sc.next();
            }
        }

        return degraus;
    }

    private void mensagemEntradaValida(int entrada) {

        if (entrada <= 0) {

            System.out.println(
                    "Você digitou uma entrada inválida. "
                            + "Digite um número inteiro maior que 0:"
            );
        }
    }

    private boolean isEntradaValida(int entrada) {

        return entrada > 0;
    }
}