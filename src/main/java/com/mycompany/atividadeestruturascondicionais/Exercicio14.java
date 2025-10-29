/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividadeestruturascondicionais;

import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        if (idade >= 18) {
            System.out.println("Você pode votar");
            System.out.println("Você deve votar");
        } else if (idade >= 16) {
            System.out.println("Você pode votar");
        } else {
            System.out.println("Você não pode votar");
        }

        sc.close();
    }
}

