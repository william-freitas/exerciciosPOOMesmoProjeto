package exercicio2.service;

import java.util.ArrayList;
import java.util.List;

import exercicio2.model.Animal;

public class ZooService {

	List<Animal> listaAnimais = new ArrayList<>();
	
	public void adicionarAnimal(Animal animal) {
		listaAnimais.add(animal);
	}
	
	public List<Animal> listarAnimais(){
		return listaAnimais;
	}
	
	public String alimentarAnimais() {
		return "Alimentando animais";
	}
	
}
