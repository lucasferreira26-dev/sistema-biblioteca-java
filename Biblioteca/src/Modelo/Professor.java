package Modelo;

//Professor é um tipo de usuário
public class Professor extends Usuario {

	public Professor(String nome, String matricula) {
		super(nome, matricula);
		// TODO Auto-generated constructor stub
	}

	// Pela regra, um professor pode fazer mais empréstimos do que um aluno
	@Override
	public int getLimiteEmprestimos() {
		return 5;
	}

	@Override
	public boolean podeEmprestar() {
		return true;
	}

}
