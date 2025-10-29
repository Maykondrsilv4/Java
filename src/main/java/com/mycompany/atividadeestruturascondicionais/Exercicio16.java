/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividadeestruturascondicionais;

import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int num1 = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = sc.nextInt();

        if (num1 > num2) {
            System.out.println("O maior número é: " + num1);
            System.out.println("O menor número é: " + num2);
        } else if (num2 > num1) {
            System.out.println("O maior número é: " + num2);
            System.out.println("O menor número é: " + num1);
        } else {
            System.out.println("Os números são iguais: " + num1);
        }

        sc.close();
    }
}
