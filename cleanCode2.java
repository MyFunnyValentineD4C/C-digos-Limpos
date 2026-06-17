package cleanCode;

import java.util.Scanner;

public class cleanCode2 {
	public static void main(String[] args) {
		
		Scanner ler = new Scanner (System.in);
		
		int senhaMestre;
		System.out.println("Cadastre uma senha ( Apenas números ): ");
		senhaMestre = ler.nextInt();
		
		double numeroSoma1;
		System.out.println("Digite um número: ");
		numeroSoma1 = ler.nextDouble();
		
		double numeroSoma2;
		System.out.println("Digite outro número: ");
		numeroSoma2 = ler.nextDouble();
		
		
		int senhaTentativa;
		System.out.println("Digite a sua senha para desbloquear a soma: ");
		senhaTentativa = ler.nextInt();
		ler.close();
		
		double soma = numeroSoma1 + numeroSoma2;
		
		if (senhaTentativa == senhaMestre) {
			System.out.println("A soma é: " +soma);
		}
		
		if (senhaTentativa != senhaMestre) {
			System.out.println("Erro, senha incorreta!");
		}
	}

}
