package exercicio2.model;

import exercicio2.modelInterface.Alimentavel;

public class Macaco extends Animal implements Alimentavel{
	
	public Macaco(String nome, int idade, String som) {
		super(nome, idade, som);
	}

	@Override
	public String emitirSom() {
		
		return "Macaco falando... UHUHUH AHAHAH";
	}

	@Override
	public String alimentar() {
		
		return "Macaco se alimentando";
	}

}
