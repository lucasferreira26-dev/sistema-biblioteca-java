package Exception;

public class UsuarioInvalidoException extends Exception {
	
	public UsuarioInvalidoException() {
		super("ERRO! Usuário inválido!");
	}

	public UsuarioInvalidoException(String erro) {
		super(erro);
	}

	
}
