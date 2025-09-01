package exercicio2.model;

public abstract class Animal {

	protected String nome;
	protected int idade;
	protected String som;
	
	public Animal(String nome, int idade, String som) {
		this.nome = nome;
		this.idade = idade;
		this.som = som;
	}

	public abstract String emitirSom();
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getIdade() {
		return idade;
	}
	public void setIdade(int idade) {
		this.idade = idade;
	}
	public String getSom() {
		return som;
	}
	public void setSom(String som) {
		this.som = som;
	}

	@Override
	public String toString() {
		return "Animal [nome=" + nome + ", idade=" + idade + ", som=" + som + "]";
	}
	
	
	
}
