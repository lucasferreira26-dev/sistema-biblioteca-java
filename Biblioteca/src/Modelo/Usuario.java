package Modelo;

public abstract class Usuario {
	private String nome;
	private String matricula;
	private int quantidadeEmprestimos; // atributo que serve para marcar a quantidade de empréstimos de cada usuário
	
	public Usuario(String nome, String matricula) {
	    this.nome = nome;
	    this.matricula = matricula;
	}

	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getMatricula() {
		return matricula;
	}
	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}
	public int getQuantidadeEmprestimos() {
		return quantidadeEmprestimos;
	}
	public void setQuantidadeEmprestimos(int quantidadeEmprestimos) {
		this.quantidadeEmprestimos = quantidadeEmprestimos;
	}
	
	// Cada vez que um determinado usuário realiza um empréstimo, a variavel quantidadeEmprestimos é incrementada
	public void incrementarEmprestimos() {
	    quantidadeEmprestimos++;
	}

	// Cada vez que um usuário realiza uma devolução a variavel quantidadeEmprestimos é decrementada
	public void decrementarEmprestimos() {
	    quantidadeEmprestimos--;
	}
	
	// As ações acima servem como bandeira para formalizar a regra limite de empréstimos. Determinados tipos de usuários terão um limite de empréstimo especifico.
	public abstract int getLimiteEmprestimos();
	
	@Override
	public String toString() {
	    return "Nome: " + nome + " | Matrícula: " + matricula;
	}


	public abstract boolean podeEmprestar();


}
