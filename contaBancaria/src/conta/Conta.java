package conta;

public class Conta {
  private String nome;
  private int nConta;
  private double saldo;
private double dInicial;

public String getNome() {
	return nome;
}
public void setNome(String nome) {
	this.nome= nome;
}

public int getNconta() {
	return nConta;
}
public void setNconta(int nConta) {
	this.nConta= nConta;
}
public double getSaldo() {
	return saldo;
}
public void setSaldo(int saldo) {
	this.saldo= saldo;
}
public double getdInicial() {
	return dInicial;
}
public void setdInicial(double dInicial) {
	this.dInicial= dInicial;
}




	
	public double Deposito(double adicao,double dInicial) {
		return adicao  + (saldo + this.dInicial);
	}
	
	public double Deposito(double adicao) {
		return adicao  + (saldo + dInicial);
	}
	
	public double Saque( double subtracao) {
		return (subtracao-saldo)-5;
	}
	
	
}
