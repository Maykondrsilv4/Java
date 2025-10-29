/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividadeestruturascondicionais;

import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a velocidade do carro (km/h): ");
        double velocidade = sc.nextDouble();

        double limite = 120;
        double multaPorKm = 10;

        if (velocidade > limite) {
            double excesso = velocidade - limite;
            double multa = excesso * multaPorKm;
            System.out.println("Velocidade acima do limite!");
            System.out.println("Excesso de velocidade: " + excesso + " km/h");
            System.out.println("Valor da multa: R$ " + multa);
        } else {
            System.out.println("Velocidade dentro do limite.");
        }

        sc.close();
    }
}
