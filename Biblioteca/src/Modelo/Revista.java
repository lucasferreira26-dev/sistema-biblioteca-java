package Modelo;

import Interfaces.Emprestavel;

// revista é um tipo de item da biblioteca e pode ser emprestado
public class Revista extends ItemBiblioteca implements Emprestavel {
	
	private int edicao;
	
	public Revista(String titulo, int edicao) {
		super(titulo);
		this.edicao = edicao;
	}

	public int getEdicao() {
		return edicao;
	}

	public void setEdicao(int edicao) {
		this.edicao = edicao;
	}

	// Cada vez que uma revista especifica é emprestada seu status fica indisponivel na biblioteca
	@Override
	public void emprestar() {
		setDisponivel(false);
		
	}

	// cada vez que uma revista é devolvida ela fica disponivel novamente
	@Override
	public void devolver() {
		setDisponivel(true);
		
	}

}
