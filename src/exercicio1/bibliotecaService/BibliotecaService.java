package exercicio1.bibliotecaService;

import java.util.ArrayList;
import java.util.List;

import exercicio1.model.Video;

public class BibliotecaService {

	private List<Video> bibliotecaVideos = new ArrayList<>();

	public List<Video> getBibliotecaVideos() {
		return bibliotecaVideos;
	}

	public void adicionarVideo(Video video) {
		bibliotecaVideos.add(video);
	}
	
	public List<Video> listarVideos() {
		return bibliotecaVideos;
	}
	
	public List<Video> buscarPorCategoria(String categoria){
		List<Video> filmesPorCategoria = new ArrayList<>();
		
		for (Video video : bibliotecaVideos) {
			if(video.getCategoria().equalsIgnoreCase(categoria)) {
				filmesPorCategoria.add(video);
			}
		}
		return filmesPorCategoria;
	}
	
	
}
