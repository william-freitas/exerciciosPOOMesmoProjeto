package exercicio2.controller;

import java.util.List;

import exercicio2.model.Animal;
import exercicio2.service.ZooService;

public class ZooController {

	ZooService zooService = new ZooService();
	
	public void adicionarAnimal(Animal animal) {
		zooService.adicionarAnimal(animal);
	}
	
	public List<Animal> listarAnimais(){
		return zooService.listarAnimais();
	}
	
	public String alimentarAnimais() {
		return zooService.alimentarAnimais();
	}
	
}
