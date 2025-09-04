package exemplos;

public class TestePessoa {

	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa();
		// ATRIBUIÇÃO DIRETA PARA O ATRIBUTO
	/*	pessoa.nome = "Ana";
		pessoa.altura = 1.87;
		pessoa.peso = 70.5;
	*/	

			pessoa.setNome("Ana");
			pessoa.setAltura(1.85);
			pessoa.setPeso(70);
			
		System.out.println("Nome:" + pessoa.getNome());
		System.out.println("Resultado IMC:" + pessoa.resultado());
	}

}
