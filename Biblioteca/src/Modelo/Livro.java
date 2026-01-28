package Modelo;

import Interfaces.Emprestavel;

// Livro é um tipo de item da biblioteca e pode ser emprestado
public class Livro extends ItemBiblioteca implements Emprestavel {

	private String autor;
	
	public Livro(String titulo, String autor) {
		super(titulo);
		this.autor = autor;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}


	// Cada vez que um livro especifico é emprestado seu status fica indisponivel na biblioteca
	@Override
	public void emprestar() {
		setDisponivel(false);
		
	}

	// cada vez que um livro é devolvido ele fica disponivel novamente
	@Override
	public void devolver() {
		setDisponivel(true);
		
	}

}
