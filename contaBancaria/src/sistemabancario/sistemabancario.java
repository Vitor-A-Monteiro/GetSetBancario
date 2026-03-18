package sistemabancario;

import java.util.Scanner;

import conta.Conta;

public class sistemabancario {
	
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	Conta conta = new Conta();
	 System.out.println("Enter client info:");
	 System.out.println("Nome:");
	 conta.setNome(sc.nextLine());
	 System.out.println("Numero da conta:");
	 conta.setNconta(sc.nextInt());
	 System.out.println("saldo:");
	 conta.setSaldo(sc.nextInt());
	 
	 System.out.println("nome :"+" "+ conta.getNome() +" "+ "numero da conta:" +" "+ conta.getNconta() + "saldo:" +" "+ conta.getSaldo());
	 
	 System.out.println(" valor a ser depositado");
	 double adicao = sc.nextDouble();	
	 conta.Deposito(adicao);
	 System.out.println(conta.Deposito(adicao));
	 
	 
	 System.out.println(" valor a ser sacado");
	 int subtracao = sc.nextInt();	
	 conta.Saque(subtracao);
	 System.out.println(conta.Saque(subtracao));
	
}
}