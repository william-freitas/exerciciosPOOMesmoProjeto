package exercicio2.view;

import java.util.List;

import exercicio2.controller.ZooController;
import exercicio2.model.Animal;
import exercicio2.model.Leao;
import exercicio2.model.Macaco;
import exercicio2.model.Papagaio;

public class Application {

	public static void main(String[] args) {
		
		ZooController zooController = new ZooController();
		
		Leao leao = new Leao("Leo", 10, "som de leão");
		Macaco macaco = new Macaco("Caco", 11, "som de macaco");
		Papagaio papagaio = new Papagaio("Pipo", 1, "som de papagaio");
		
		zooController.adicionarAnimal(leao);
		zooController.adicionarAnimal(macaco);
		zooController.adicionarAnimal(papagaio);
		
		List<Animal> listaAnimais = zooController.listarAnimais();
		for (Animal animal : listaAnimais) {
			System.out.println(animal);
		}
		
		System.out.println("======================================");

		System.out.println(zooController.alimentarAnimais());
		
		System.out.println(leao.alimentar());
		System.out.println(macaco.alimentar());
		
		System.out.println("======================================");
		System.out.println(leao.emitirSom());
		System.out.println(macaco.emitirSom());
		System.out.println(papagaio.emitirSom());
		
		
	}

}
