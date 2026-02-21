package view;
import controller.Metodos;

public class Main {
	public static void main (String args [ ]) {
		
		int [ ] vet = Metodos.popula_vet();
		int result = Metodos.negativo(vet, vet.length - 1);
		System.out.printf ("\n O vetor possui %d números negativos! ", result);
	}
}
