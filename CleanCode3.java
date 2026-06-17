package cleanCode;

import java.util.Scanner;

public class CleanCode3 {
	public static void main(String[] args) {
		
		int Valores [] = new int [4];	
		Scanner ler = new Scanner (System.in);
		
		for (int i = 0; i < 4; i++) {
			System.out.println("Informe o " +(i+1) + "º valor: ");
			Valores[i] = ler.nextInt();
		}
		for (int i = 0; i<4; i++) {
			System.out.println(" " +(i+1) +"º valor: " +Valores[i]);
		}
		ler.close();
	}

}
