/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividadeestruturascondicionais;

import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: R$ ");
        double valor = sc.nextDouble();

        double desconto;
        if (valor > 100) {
            desconto = 0.10; // 10%
        } else {
            desconto = 0.05; // 5%
        }

        double valorFinal = valor - (valor * desconto);

        System.out.println("Valor final a pagar: R$ " + valorFinal);

        sc.close();
    }
}
