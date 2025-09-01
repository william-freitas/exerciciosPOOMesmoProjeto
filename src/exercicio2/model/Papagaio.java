package exercicio2.model;

public class Papagaio extends Animal {
	
	public Papagaio(String nome, int idade, String som) {
		super(nome, idade, som);
	}

	@Override
	public String emitirSom() {
		
		return "Papagaio falando... fiufiu, Cadê o pé Lôrô?";
	}

}
