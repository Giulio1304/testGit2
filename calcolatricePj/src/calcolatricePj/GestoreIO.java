package calcolatricePj;

import java.util.Scanner;

public class GestoreIO {
	String leggiStringa(String suggerimento) {
		System.out.println(suggerimento);
		//Istanzio l'oggetto Scanner per gli input dinamici
		Scanner input = new Scanner(System.in);
		return input.nextLine(); //nextLine è il metodo che fa fare input dinamico
	}

	int leggiIntero(String suggerimento) {
		System.out.println(suggerimento);
		Scanner input = new Scanner(System.in);
		return Integer.parseInt(input.nextLine()); 
	}  

	double leggiDecimale(String suggerimento) {
		System.out.println(suggerimento);
		Scanner input = new Scanner(System.in);
		return Double.parseDouble(input.nextLine()); 
	}

	void menu() {
		System.out.println("*******MENU******");
		System.out.println("1)SOMMA");
		System.out.println("2)SOTTRAZIONE");
		System.out.println("3)PRODOTTO");
		System.out.println("4)DIVISIONE");
		System.out.println("5)RESTO");
		System.out.println("6)ESCI");
		System.out.println("******************");
	}
}
