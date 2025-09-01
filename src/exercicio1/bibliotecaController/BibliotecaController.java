package exercicio1.bibliotecaController;

import java.util.List;

import exercicio1.bibliotecaService.BibliotecaService;
import exercicio1.model.Video;

public class BibliotecaController {

	BibliotecaService bibliotecaService = new BibliotecaService();
	
	public List<Video> getBibliotecaVideos() {
		return bibliotecaService.getBibliotecaVideos();
	}

	public void adicionarVideo(Video video) {
		bibliotecaService.adicionarVideo(video);
	}
	
	public List<Video> listarVideos() {
		return bibliotecaService.listarVideos();
	}
	
	public List<Video> buscarPorCategoria(String categoria){
		return bibliotecaService.buscarPorCategoria(categoria);
	}
	
}
