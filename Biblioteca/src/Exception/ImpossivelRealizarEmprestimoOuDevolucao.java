package Exception;

public class ImpossivelRealizarEmprestimoOuDevolucao extends Exception {

	public ImpossivelRealizarEmprestimoOuDevolucao() {
		super("Não há usuários ou itens cadastrados!");
	}

	public ImpossivelRealizarEmprestimoOuDevolucao(String erro) {
		super(erro);
	}
	
	
	
}
