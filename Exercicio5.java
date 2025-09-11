package com.mycompany.aula5_2;

import java.util.Scanner;
import java.util.Random;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numeroSecreto = rand.nextInt(100) + 1; // número de 1 a 100
        int tentativa, tentativas = 0;

        do {
            System.out.print("Digite seu palpite (1 a 100): ");
            tentativa = sc.nextInt();
            tentativas++;

            if (tentativa > numeroSecreto) {
                System.out.println("O número é menor!");
            } else if (tentativa < numeroSecreto) {
                System.out.println("O número é maior!");
            } else {
                System.out.println("Parabéns! Você acertou em " + tentativas + " tentativas!");
            }
        } while (tentativa != numeroSecreto);

        sc.close();
    }
}
