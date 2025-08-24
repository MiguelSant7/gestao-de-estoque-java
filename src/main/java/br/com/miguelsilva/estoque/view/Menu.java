package br.com.miguelsilva.estoque.view;

// Importações

import br.com.miguelsilva.estoque.controller.ProdutoControllerDB;
import br.com.miguelsilva.estoque.model.Produto;

import java.util.*;

/**
 * Classe que representa o menu interativo do sistema de gestão de estoque.
 * <p>
 * Responsável por exibir opções para o usuário, ler entradas e delegar operações
 * para os controladores de produtos, seja usando arquivo ou banco de dados.
 */
public class Menu {
    private Scanner scanner = new Scanner(System.in);

    //** Controladores para backend baseado em arquivo ou banco de dados */
    private ProdutoControllerDB controllerArquivo = new ProdutoControllerDB();
    private ProdutoControllerDB controllerDB = new ProdutoControllerDB();

    /** Define se a aplicação usará banco de dados ou arquivo*/
    private boolean usarBanco = false;

    /**
     * Exibe o menu principal e processa a escolha do usuário.
     * Pergunta inicialmente se deseja usar banco de dados ou arquivo.
     */
    public void exibirMenu() {
        System.out.print("Deseja usar Banco de Dados? (s/n): ");
        String resp = scanner.nextLine();
        usarBanco = resp.equalsIgnoreCase("s");

        int opcao;
        do {
            System.out.println("\n=== Sistema de Gestão de Estoque ===");
            System.out.println("1. Cadastrar produto");
            System.out.println("2. Editar produto");
            System.out.println("3. Remover produto");
            System.out.println("4. Listar produtos");
            System.out.println("5. Relatório de produtos em falta");
            if (!usarBanco) {
                System.out.println("6. Salvar dados (arquivo)");
                System.out.println("7. Carregar dados (arquivo)");
            }
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> editar();
                case 3 -> remover();
                case 4 -> listar();
                case 5 -> relatorio();
                case 6 -> {
                    if (!usarBanco) controllerArquivo.salvarDadosEmArquivo("produtos.txt");
                }
                case 7 -> {
                    if (!usarBanco) controllerArquivo.carregarDadosDoArquivo("produtos.txt");
                }
            }
        } while (opcao != 0);
    }

    /**
     * Lê dados do usuário para cadastrar um novo produto.
     * Adiciona o produto no backend selecionado (arquivo ou banco de dados).
     */
    private void cadastrar() {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Quantidade: ");
        int qtd = scanner.nextInt();
        System.out.print("Preço: ");
        double preco = scanner.nextDouble();

        Produto p = new Produto(id, nome, qtd, preco);
        if (usarBanco) controllerDB.adicionarProduto(p);
        else controllerArquivo.adicionarProduto(p);
    }

    /**
     * Lê dados do usuário para editar um produto existente.
     * Atualiza o produto no backend selecionado.
     */
    private void editar() {
        System.out.print("ID do produto a editar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();
        System.out.print("Nova quantidade: ");
        int qtd = scanner.nextInt();
        System.out.print("Novo preço: ");
        double preco = scanner.nextDouble();

        Produto p = new Produto(id, nome, qtd, preco);
        if (usarBanco) {
            controllerDB.editarProduto(p);
        } else {
            controllerArquivo.editarProduto(p);
        }
    }

    /** Lê o ID do usuário e remove o produto correspondente do backend selecionado. */
    private void remover() {
        System.out.print("ID do produto a remover: ");
        int id = scanner.nextInt();
        if (usarBanco) controllerDB.removerProduto(id);
        else controllerArquivo.removerProduto(id);
    }

    /**
     * Lista todos os produtos do backend selecionado.
     * Exibe cada produto no console usando System.out.println.
     */
    private void listar() {
        List<Produto> lista = usarBanco ? controllerDB.listarProdutos() : controllerArquivo.listarProdutos();
        lista.forEach(System.out::println);
    }

    /** Gera e exibe um relatório de produtos cuja quantidade esteja abaixo de um valor mínimo. */
    private void relatorio() {
        System.out.print("Quantidade mínima: ");
        int minimo = scanner.nextInt();
        List<Produto> lista = usarBanco ? controllerDB.gerarRelatorioProdutosEmFalta(minimo) :
                controllerArquivo.gerarRelatorioProdutosEmFalta(minimo);
        lista.forEach(System.out::println);
    }
}
