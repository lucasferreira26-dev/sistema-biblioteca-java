package Modelo;

public abstract class ItemBiblioteca {
	private static int contador = 0; // atributo estático para auxiliar no incremento do id
	
	private int id;
	private String titulo;
	private boolean disponivel;
	
	public ItemBiblioteca(String titulo) {
		this.id = ++contador; // o id é incrementado automaticamente cada vez que um novo item é cadastrado no sistema
	    this.titulo = titulo;
	    this.disponivel = true; // cada vez que um item é cadastrado ele já fica disponivel
	}
	
	// Métodos getters e setters, caso queiramos utilizar os atributos em outras classes
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public boolean isDisponivel() {
		return disponivel;
	}
	public void setDisponivel(boolean disponivel) {
		this.disponivel = disponivel;
	}
	
	// Método toString para que determinado item "fale de se si mesmo" ou se identifique
	@Override
	public String toString() {
	    return "ID: " + id + " | Título: " + titulo + " | Disponível: " + disponivel;
	}
}
