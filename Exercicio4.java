package com.mycompany.aula5_2;
import java.util.Scanner;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;
        String gmail = null;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar Gmail");
            System.out.println("2 - Consultar Gmail");
            System.out.println("3 - Sair");
            System.out.println("4 - Homenagem ao Ozzy");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o seu Gmail: ");
                    gmail = sc.nextLine();
                    System.out.println("Gmail cadastrado com sucesso!");
                    break;

                case 2:
                    if (gmail != null) {
                        System.out.println("Gmail cadastrado: " + gmail);
                    } else {
                        System.out.println("Gmail não encontrado.");
                    }
                    break;

                case 3:
                    System.out.println("Saindo... Até logo!");
                    break;

                case 4:
                    System.out.println("\n🎸 Homenagem ao Ozzy Osbourne 🎸");
                    System.out.println("Ozzy vulgo conhecido como o 'Principe das Trevas', ");
                    System.out.println("um dos maiores icones do Heavy Metal e vocalista do Black Sabbath.");
                    System.out.println("Mama, I'm Coming Home sempre vai ser uma das suas músicas mais marcantes, ");
                    System.out.println("falando sobre amor, retorno e resgate dos seus vicios. 🤘");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 3);

        sc.close();
    }
}

