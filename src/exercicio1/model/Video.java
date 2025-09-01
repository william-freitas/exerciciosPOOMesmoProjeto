package exercicio1.model;

public class Video {

	private String titulo;
	private String categoria;
	private int visualizacoes;
	
	public Video(String titulo, String categoria) {
		this.titulo = titulo;
		this.categoria = categoria;
		this.visualizacoes = 0;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public int getVisualizacoes() {
		return visualizacoes;
	}

	public void setVisualizacoes(int visualizacoes) {
		this.visualizacoes = visualizacoes;
	}
	
	public String exibir() {
		return "Assistindo " + this.titulo + " - Categoria: " + this.categoria;
	}
	
	public void incrementarVisualizacao() {
		this.visualizacoes ++;
	}

	@Override
	public String toString() {
		return "Titulo: " + titulo + ", Categoria: " + categoria + ", Visualizações: " + visualizacoes;
	}
	
	
}
