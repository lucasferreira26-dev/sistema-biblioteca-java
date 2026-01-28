package Modelo;

import java.time.LocalDate;

import Interfaces.Emprestavel;

public class Emprestimo {

    private Usuario usuario;
    private Emprestavel item;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private boolean ativo;

    public Emprestimo(Usuario usuario, Emprestavel item) {
        this.usuario = usuario;
        this.item = item;
        this.dataEmprestimo = LocalDate.now();
        this.ativo = true;
    }

	public void finalizar() {
        this.dataDevolucao = LocalDate.now();
        this.ativo = false;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Emprestavel getItem() {
        return item;
    }

}
