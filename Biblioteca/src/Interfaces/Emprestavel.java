package Interfaces;

// "Contrato" estabelece os comportamentos com relação aos itens da biblioteca
public interface Emprestavel {

	void emprestar();
	void devolver();
	boolean isDisponivel();
}
