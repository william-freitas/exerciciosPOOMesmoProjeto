package exercicio1.view;

import java.util.ArrayList;
import java.util.List;

import exercicio1.bibliotecaController.BibliotecaController;
import exercicio1.model.Video;

public class Application {

	public static void main(String[] args) {
		
		BibliotecaController biblioteca = new BibliotecaController();
		
		Video video1 = new Video("Aula 1 de java", "Programação");
		Video video2 = new Video("História do Brasil", "História");
		Video video3 = new Video("Cálculo 1", "Matemática");
		Video video4 = new Video("Aula 2 de java", "Programação");
		
		biblioteca.adicionarVideo(video1);
		biblioteca.adicionarVideo(video2);
		biblioteca.adicionarVideo(video3);
		biblioteca.adicionarVideo(video4);
		
		List<Video> listaVideos = biblioteca.listarVideos();
		for (Video video : listaVideos) {
			System.out.println(video);
		}
		
		System.out.println(video1.exibir()); 
		video1.incrementarVisualizacao();
		System.out.println(video2.exibir()); 
		video2.incrementarVisualizacao();
		
		System.out.println("==========================");
		
		listaVideos = biblioteca.listarVideos();
		for (Video video : listaVideos) {
			System.out.println(video);
		}
		
		System.out.println("==========================");
		
		List<Video> filmesPorCategoria = new ArrayList<>();
		filmesPorCategoria = biblioteca.buscarPorCategoria("Programação");
		
		for (Video video : filmesPorCategoria) {
			System.out.println(video);
		}
		
		
	}

}
