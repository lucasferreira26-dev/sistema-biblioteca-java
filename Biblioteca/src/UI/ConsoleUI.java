package UI;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import Exception.ImpossivelRealizarEmprestimoOuDevolucao;
import Exception.ItemIndisponivelException;
import Exception.NaoPossuiEmprestimosAtivos;
import Exception.UsuarioInvalidoException;
import Interfaces.Emprestavel;
import Modelo.Aluno;
import Modelo.Emprestimo;
import Modelo.ItemBiblioteca;
import Modelo.Livro;
import Modelo.Professor;
import Modelo.Revista;
import Modelo.Usuario;
import Service.BibliotecaService;
import Service.EmprestimoService;

public class ConsoleUI {

    private BibliotecaService bibliotecaService;
    private EmprestimoService emprestimoService;
    private Scanner scanner;

    public ConsoleUI() {
        this.bibliotecaService = new BibliotecaService();
        this.emprestimoService = new EmprestimoService();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar(){
        int opcao;

        do {
            mostrarMenu();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    menuCadastro();
                    break;
                case 2:
                	bibliotecaService.listarUsuarios();
                    break;
                case 3:
                	bibliotecaService.listarItens();
                    break;
                case 4:
					fluxoEmprestimo();
                    break;
                case 5:
                	fluxoDevolucao();
                    break;
                case 6:
                	buscarUsuario();
                	break;
                case 7:
                	buscarItem();
                	break;
                case 0:
                	System.out.println("Saindo...");
                	break;
                default:
                	opcaoInvalida();
            }

        } while (opcao != 0);
    }
    
    private void mostrarMenu() {
        System.out.println("""
    ========================================
               📚 SISTEMA DE BIBLIOTECA
    ========================================
    1 - Menu de Cadastro
    2 - Listar Usuários
    3 - Listar Itens
    4 - Realizar Empréstimo
    5 - Realizar Devolução
    6 - Buscar Usuário
    7 - Buscar Item
    0 - Sair
    ========================================
    """);
    }

    
    private int lerOpcao() {

        while (true) {
            try {
                System.out.print("Escolha uma opção: ");
                int opcao = scanner.nextInt();
                return opcao;

            } catch (InputMismatchException e) {
                System.out.println("❌ Entrada inválida! Digite apenas números.");
            }
        }
    }

    
    
    private void menuCadastro() {
        int opcao;
        do {
            mostrarMenuCadastro();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                	cadastrarUsuario();
                	break;
                case 2:
                	cadastrarItem();
                	break;
                case 0:
                	System.out.println("Voltando...");
                	break;
                default:
                	opcaoInvalida();
            }

        } while (opcao != 0);
    }

    
    public void mostrarMenuCadastro() {
    	System.out.println("----------------------------------------\r\n"
    			+ "📌 CADASTRO\r\n"
    			+ "----------------------------------------\r\n"
    			+ "1 - Cadastrar Usuário\r\n"
    			+ "2 - Cadastrar Item\r\n"
    			+ "0 - Voltar\r\n"
    			+ "----------------------------------------\r\n"
    			);
    }
    
    private void opcaoInvalida() {
        System.out.println("\n❌ Opção inválida. Tente novamente.");
    }

    
    private void cadastrarUsuario() {

        scanner.nextLine(); // limpar buffer

        System.out.println("\n👤 Cadastro de Usuário");
        
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();

        System.out.println("Tipo:");
        System.out.println("1 - Aluno");
        System.out.println("2 - Professor");
        System.out.print("Escolha: ");
        int tipo = scanner.nextInt();

        Usuario usuario;

        if (tipo == 1) {
            usuario = new Aluno(nome, matricula);
        } else if (tipo == 2) {
            usuario = new Professor(nome, matricula);
        } else {
            System.out.println("❌ Tipo inválido.");
            return;
        }

        try {
            bibliotecaService.cadastrarUsuario(usuario);
            System.out.println("✅ Usuário cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private void cadastrarItem() {

        scanner.nextLine();

        System.out.println("\n📘 Cadastro de Item");
        System.out.println("1 - Livro");
        System.out.println("2 - Revista");
        System.out.print("Escolha: ");
        int tipo = scanner.nextInt();

        scanner.nextLine(); // limpar buffer

        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        ItemBiblioteca item;

        if (tipo == 1) {
            System.out.print("Autor: ");
            String autor = scanner.nextLine();
            item = new Livro(titulo, autor);
        } else if (tipo == 2) {
            System.out.print("Número da edição: ");
            int edicao = scanner.nextInt();
            item = new Revista(titulo, edicao);
        } else {
            System.out.println("❌ Tipo inválido.");
            return;
        }

        try {
            bibliotecaService.cadastrarItem(item);
            System.out.println("✅ Item cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private Usuario selecionarUsuario() throws ImpossivelRealizarEmprestimoOuDevolucao{

        List<Usuario> usuarios = bibliotecaService.getUsuarios();
        
        if(usuarios.isEmpty()) {
        	throw new ImpossivelRealizarEmprestimoOuDevolucao();
        }

        System.out.println("\nSelecione o usuário:");

        for (int i = 0; i < usuarios.size(); i++) {
            Usuario u = usuarios.get(i);
            System.out.println((i + 1) + " - " + u.getNome());
        }

        int opcao = lerOpcao();

        if (opcao < 1 || opcao > usuarios.size()) {
            throw new ImpossivelRealizarEmprestimoOuDevolucao("Usuário inválido.");
        }

        return usuarios.get(opcao - 1);
    }

    private Emprestavel selecionarItem() throws ImpossivelRealizarEmprestimoOuDevolucao {

        List<ItemBiblioteca> itens = bibliotecaService.getItens();

        if(itens.isEmpty()) {
        	throw new ImpossivelRealizarEmprestimoOuDevolucao();
        }
        
        System.out.println("\nSelecione o item:");

        for (int i = 0; i < itens.size(); i++) {
            ItemBiblioteca item = itens.get(i);
            System.out.println((i + 1) + " - " + item.getTitulo());
        }

        int opcao = lerOpcao();

        if (opcao < 1 || opcao > itens.size()) {
            throw new ImpossivelRealizarEmprestimoOuDevolucao("item não encontrado!");
        }

        return (Emprestavel) itens.get(opcao - 1);
    }
    
    private void fluxoEmprestimo(){

        try {
    	System.out.println("\n🔄 REALIZAR EMPRÉSTIMO");

        Usuario usuario;
		
        usuario = selecionarUsuario();
        ItemBiblioteca item = (ItemBiblioteca) selecionarItem();

        System.out.println("\nConfirma o empréstimo?");
        System.out.println("Usuário: " + usuario.getNome());
        System.out.println("Item: " + item.getTitulo());
        System.out.println("1 - Confirmar");
        System.out.println("0 - Cancelar");

        int confirmacao = lerOpcao();

        if (confirmacao != 1) {
              System.out.println("Operação cancelada.");
              return;
        }

        emprestimoService.realizarEmprestimo(usuario, (Emprestavel) item);

        System.out.println("\n✅ Empréstimo realizado com sucesso!");
        } catch(ImpossivelRealizarEmprestimoOuDevolucao e) {
        	System.out.println(e.getMessage());
        } catch(ItemIndisponivelException e) {
        	System.out.println(e.getMessage());
        } catch(UsuarioInvalidoException e) {
        	System.out.println(e.getMessage());
        }
    }
    
    private void fluxoDevolucao() {

        try {
            System.out.println("\n🔄 REALIZAR DEVOLUÇÃO");

            Usuario usuario = selecionarUsuario();

            List<Emprestimo> emprestimos = emprestimoService.getEmprestimosAtivosPorUsuario(usuario);
                    
            System.out.println("\nSelecione o item para devolução:");

            for (int i = 0; i < emprestimos.size(); i++) {
                Emprestimo e = emprestimos.get(i);
                ItemBiblioteca item = (ItemBiblioteca) e.getItem();
                System.out.println((i + 1) + " - " + item.getTitulo());
            }

            int opcao = lerOpcao();

            if (opcao < 1 || opcao > emprestimos.size()) {
                System.out.println("❌ Opção inválida.");
                return;
            }

            Emprestimo selecionado = emprestimos.get(opcao - 1);

            System.out.println("\nConfirmar devolução?");
            System.out.println("Item: " + ((ItemBiblioteca) selecionado.getItem()).getTitulo());
            System.out.println("1 - Confirmar");
            System.out.println("0 - Cancelar");

            int confirmacao = lerOpcao();

            if (confirmacao != 1) {
                System.out.println("Operação cancelada.");
                return;
            }

            emprestimoService.realizarDevolucao(
                    usuario,
                    selecionado.getItem()
            );

            System.out.println("\n✅ Devolução realizada com sucesso!");

        } catch (NaoPossuiEmprestimosAtivos e) {
            System.out.println("\n❌ " + e.getMessage());
        } catch(ImpossivelRealizarEmprestimoOuDevolucao e) {
        	System.out.println(e.getMessage());
        }
    }
    
    private void buscarUsuario() {
    	
    	scanner.nextLine(); // Limpa Buffer para evitar trastornos com o scanner
        System.out.println("🔎 BUSCAR USUÁRIO");
        System.out.print("Digite a matrícula: ");
        String matricula = scanner.nextLine();

        Usuario usuario = bibliotecaService.buscarUsuarioPorMatricula(matricula);

        if (usuario == null) {
            System.out.println("❌ Usuário não encontrado.");
        } else {
            System.out.println("✅ Usuário encontrado:");
            System.out.println(usuario);
        }
    }
    
    private void buscarItem() {

    	scanner.nextLine(); 
        System.out.println("🔎 BUSCAR ITEM");
        System.out.print("Digite o ID do item(Digite apenas números): ");
        int id = Integer.parseInt(scanner.nextLine());

        ItemBiblioteca item = bibliotecaService.buscarItemPorId(id);

        if (item == null) {
            System.out.println("❌ Item não encontrado.");
        } else {
            System.out.println("✅ Item encontrado:");
            System.out.println(item);
        }
    }


}
