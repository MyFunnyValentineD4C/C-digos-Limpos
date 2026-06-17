package cleanCode;

import java.util.Scanner;

public class CleanCode1 {
	public static void main(String[] args) {
		
		Scanner ler = new Scanner (System.in);
		
		double valorMultiplo;
		System.out.println("Informe um valor");
		valorMultiplo = ler.nextDouble();
		ler.close();
		
		if (valorMultiplo % 5 == 0) {
			System.out.println("O número " +valorMultiplo +" é múltiplo de 5");
		}
		if (valorMultiplo % 5 >= 1) {
			System.out.println("O número " +valorMultiplo + " não é múltiplo de 5");
		}
	}

}
