package exemplos;

public class Conta {
	//ATRIBUTOS
	int numero;
	String titular;
	double saldo;
	
		//COMPORTAMENTOS DA CLASSE - MÉTODOS
		//MÉTODO SEM RETORNO
		public void deposito(double valor) {
			saldo += valor;
			System.out.println("Depósito efetuado com sucesso!");
		}
		//MÉTODO COM RETORNO
		public boolean saque(double valor) {
			if (saldo >= valor) {
				saldo -= valor;
				//System.out.println("Saque efetuado!");
				return true;
			} else {
				//System.out.println("Saque não efetuado!");
				return false;
		}
	}
		
}

