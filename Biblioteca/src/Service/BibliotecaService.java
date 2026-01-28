package Service;

import java.util.ArrayList;
import java.util.List;

import Modelo.ItemBiblioteca;
import Modelo.Usuario;

// A biblioteca se encarrega de cadastrar, listar, e pesquisar usuários e itens
public class BibliotecaService {
	
	private List<Usuario> usuarios;
	private List<ItemBiblioteca> itens;
	
	public BibliotecaService() {
		usuarios = new ArrayList<>();
		itens = new ArrayList<>();
	}

	public List<Usuario> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(List<Usuario> usuarios) {
		this.usuarios = usuarios;
	}

	public List<ItemBiblioteca> getItens() {
		return itens;
	}

	public void setItens(List<ItemBiblioteca> itens) {
		this.itens = itens;
	}
	
	public void cadastrarUsuario(Usuario usuario) throws Exception {

	    if (usuario == null) {
	        throw new IllegalArgumentException("Usuário inválido.");
	    }

	    if (usuario.getNome() == null || usuario.getNome().isBlank()) {
	        throw new IllegalArgumentException("Nome não pode ser vazio.");
	    }

	    if (usuario.getMatricula() == null || usuario.getMatricula().isBlank()) {
	        throw new IllegalArgumentException("Matrícula inválida.");
	    }

	    // Verifica duplicidade
	    for (Usuario u : usuarios) {
	        if (u.getMatricula().equals(usuario.getMatricula())) {
	            throw new Exception("Já existe usuário com essa matrícula.");
	        }
	    }

	    usuarios.add(usuario);
	}

	
	public void cadastrarItem(ItemBiblioteca item) throws Exception {

	    if (item == null) {
	        throw new IllegalArgumentException("Item inválido.");
	    }

	    if (item.getTitulo() == null || item.getTitulo().isBlank()) {
	        throw new IllegalArgumentException("Título não pode ser vazio.");
	    }

	    // Verifica duplicidade
	    for (ItemBiblioteca i : itens) {
	        if (i.getTitulo().equalsIgnoreCase(item.getTitulo())) {
	            throw new Exception("Item já cadastrado.");
	        }
	    }

	    item.setDisponivel(true);
	    itens.add(item);
	}

	public void listarItens() {
		if(itens.isEmpty()) {
			System.out.println("Não há itens cadastrados!");
		} else {
    		for(ItemBiblioteca i : itens) {
    			System.out.println(i + "\n");
    		}
    	}
		
	}
	
	public void listarUsuarios() {
		if(usuarios.isEmpty()) {
    		System.out.println("Não há usuários cadastrados!");
    	} else {
    		for(Usuario u : usuarios) {
    			System.out.println(u + "\n");
    		}
    	}
		
	}
	
	public ItemBiblioteca buscarItemPorId(int id) {
	    for(ItemBiblioteca i : itens) {
	        if(i.getId() == id) {
	            return i;
	        }
	    }
	    return null;
	}
	
	public Usuario buscarUsuarioPorMatricula(String matricula) {
	    for(Usuario u : usuarios) {
	        if(u.getMatricula().equalsIgnoreCase(matricula)) {
	            return u;
	        }
	    }
	    return null;
	}

	
}
