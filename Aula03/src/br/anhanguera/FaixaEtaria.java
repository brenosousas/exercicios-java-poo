package br.anhanguera;

import java.util.Scanner;

public class FaixaEtaria {

	public static void main(String[] args) {
		int idade = 0;
		Scanner input = new Scanner(System.in);
		idade = input.nextInt();
		
		if(idade < 0) {
			System.out.println("Idade inválida");
		} else if(idade >= 0 && idade <=12) {
			System.out.println("Você é uma criança!");
		} else if( idade >= 13 && idade <= 17) {
			System.out.println("Você é uma adolescente");
		} else if(idade >= 18 && idade <= 59) {
			System.out.println("Você é um adulto");
		} else {
			System.out.println("Voce é um idoso!");
		}

	}

}
