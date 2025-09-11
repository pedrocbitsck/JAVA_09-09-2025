package com.mycompany.aula5_2;
import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nota, soma = 0;
        int i = 1;

        do {
            System.out.print("Digite a " + i + "ª nota (0 a 10): ");
            nota = sc.nextDouble();
            if (nota >= 0 && nota <= 10) {
                soma += nota;
                i++;
            } else {
                System.out.println("Nota inválida! Digite novamente.");
            }
        } while (i <= 4);

        double media = soma / 4;
        System.out.println("Média do aluno: " + media);
        sc.close();
    }
}
