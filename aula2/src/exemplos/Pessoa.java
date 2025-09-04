package exemplos;

public class Pessoa {
	private String nome;
	private double peso, altura;

	//MÉTODO PARA ENTRADA DE DADOS
	public void setNome(String nome) {
		this.nome = nome;
	}
	//MÉTODO PARA RETORNO DO ATRIBUTO
	public String getnNome() {
		return nome;
	}
	
	public double getPeso() {
		return peso;
	}
	public void setPeso(double peso) {
		if (peso <= 0) {
			System.out.println("Peso inválido");
		}else {
		this.peso = peso; }
	}
	public double getAltura() {
		return altura;
	}
	public void setAltura(double altura) {
		this.altura = altura;
	}
	public String getNome() {
		return nome;
	}
	// ENCAPSULAMENTO
	private double calcularIMC() {
		return peso / (altura * altura);
	}

	public String resultado() {
		if (calcularIMC() < 18.5) {
			return "Abaixo do peso";
		} else if (calcularIMC() <= 24.9) {
			return "Peso ideal";
		} else {
			return "Acima do peso";
		}
	}
}
