package controller;
import java.util.Scanner;

public class Metodos {
	static Scanner sc = new Scanner (System.in);

	public static int [ ] popula_vet () {
		
		System.out.println("Defina o tamanho do vetor: ");
		int length = sc.nextInt();
		int [ ] vet = new int [length];
		
		for (int i = 0; i < length; i++) {			
			vet [i] = (int) (Math.random() * (50 - (-50) + 1)) + (-50);			
		}
		
		for (int i = 0; i < length; i++) {
			System.out.print(vet[i] + " | ");
		}
		
		return vet;
	}
	
	public static int negativo (int [ ] vet, int length) {
			
		// Condição de parada depois que a função percorrer todo o vetor, depoiis de chegar ao índice 0
		
		if (length < 0) {
			return 0;
		}
		
		// Para cata elemento do vetor: caso seja menor que 0 soma +1 ao resultado da recursão anterior (length - 1) 
		// ou não soma nada e passa para o próximo elemento do vetor
		
		if (vet[length] < 0) {
			return 1 + negativo(vet, length - 1);
		}
		
		else {
			return negativo(vet, length - 1);
		}
	}
}
