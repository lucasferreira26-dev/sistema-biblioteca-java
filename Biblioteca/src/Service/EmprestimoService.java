package Service;

import java.util.ArrayList;
import java.util.List;

import Exception.ImpossivelRealizarEmprestimoOuDevolucao;
import Exception.ItemIndisponivelException;
import Exception.NaoPossuiEmprestimosAtivos;
import Exception.UsuarioInvalidoException;

import Interfaces.Emprestavel;

import Modelo.Emprestimo;
import Modelo.Usuario;

// Aqui onde está a maior regra do negócio, onde acontece a lógica para formalizar empréstimos e devoluções
public class EmprestimoService {
	
	private List<Emprestimo> emprestimos = new ArrayList<>();


	public void realizarEmprestimo(Usuario usuario, Emprestavel item)
	        throws ItemIndisponivelException, UsuarioInvalidoException{

	    if (!item.isDisponivel()) {
	        throw new ItemIndisponivelException("Item já está emprestado.");
	    }

	    if (!usuario.podeEmprestar()) {
	        throw new UsuarioInvalidoException("Usuário atingiu limite de empréstimos.");
	    }

	    item.emprestar();
	    usuario.incrementarEmprestimos();

	    Emprestimo emprestimo = new Emprestimo(usuario, item);
	    emprestimos.add(emprestimo);
	}
	
	public void realizarDevolucao(Usuario usuario, Emprestavel item) throws NaoPossuiEmprestimosAtivos  { 
		
		for (Emprestimo e : emprestimos) { 
			if (e.getUsuario().equals(usuario) && e.getItem().equals(item) && e.isAtivo()) { 
				item.devolver(); 
				usuario.decrementarEmprestimos(); 
				e.finalizar(); 
				return; 
			  } 
			} 
		throw new NaoPossuiEmprestimosAtivos(); 
		}

	// Esse método é especifico apenas para os usuários que estão com empréstimos ativo
	public List<Emprestimo> getEmprestimosAtivosPorUsuario(Usuario usuario) throws ImpossivelRealizarEmprestimoOuDevolucao {

	    List<Emprestimo> ativos = new ArrayList<>();

	    for (Emprestimo e : emprestimos) {
	        if (e.getUsuario().equals(usuario) && e.isAtivo()) {
	            ativos.add(e);
	        }
	    }
	    
	    if (ativos.isEmpty()) {
	        throw new ImpossivelRealizarEmprestimoOuDevolucao();
	    }

	    return ativos;
	}
	
}
