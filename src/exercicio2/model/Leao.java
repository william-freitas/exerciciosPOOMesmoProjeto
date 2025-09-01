package exercicio2.model;

import exercicio2.modelInterface.Alimentavel;

public class Leao extends Animal implements Alimentavel {
	
	
	public Leao(String nome, int idade, String som) {
		super(nome, idade, som);
	}
	
	
	@Override
	public String emitirSom() {
		
		return "Rugido de leão: HHHHHHWWWWWOOOOOOOWWWWWWHHHH";
	}

	@Override
	public String alimentar() {
		
		return "Leão se alimentando";
	}


}
