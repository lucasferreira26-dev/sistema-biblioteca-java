package Exception;

public class ItemIndisponivelException extends Exception {
	
	public ItemIndisponivelException() {
		super("O item não está disponivel!");
	}

	public ItemIndisponivelException(String erro) {
		super(erro);
	}

	
}
