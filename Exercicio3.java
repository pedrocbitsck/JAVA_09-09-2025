package com.mycompany.aula5_2;

public class Exercicio3 {
    public static void main(String[] args) {
        int contador = 10;

        do {
            System.out.println(contador);
            contador--;
            try {
                Thread.sleep(1000); // pausa de 1 segundo
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } while (contador >= 1);

        System.out.println("FIM!");
    }
}
