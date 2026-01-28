package Modelo;

// Aluno é um tipo de usuário
public class Aluno extends Usuario {

	public Aluno(String nome, String matricula) {
		super(nome, matricula);
		// TODO Auto-generated constructor stub
	}

	// O aluno terá um limite de empréstimo de apenas 3 itens, formalizando a regra do método abstrato LimiteEmprestimo na classe Usuario
	@Override
	public int getLimiteEmprestimos() {
		return 3;
	}

	@Override
	public boolean podeEmprestar() {
		return true;
	}

}
