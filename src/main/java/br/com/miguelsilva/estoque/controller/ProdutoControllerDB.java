package br.com.miguelsilva.estoque.controller;


// Importações de classes necessárias

import br.com.miguelsilva.estoque.dao.ProdutoDAO;
import br.com.miguelsilva.estoque.model.Produto;
import br.com.miguelsilva.estoque.model.Estoque;

// Importações
import java.io.*;
import java.util.List;

/**
 * Classe responsável por controlar os produtos.
 * Faz a ponte entre a camada DAO (banco de dados) e a camada de visualização.
 */
public class ProdutoControllerDB {
    private ProdutoDAO dao = new ProdutoDAO();
    private Estoque estoque = new Estoque();

    /**
     * Adiciona um produto no banco de dados.
     *
     * @param produto parametro de objeto do tipo Produto a ser adicionado
     */
    public void adicionarProduto(Produto produto) {
        dao.adicionarProduto(produto);
    }

    /**
     * Edita um produto existente no banco de dados.
     *
     * @param produto parametro de objeto Produto com os novos dados
     * @param id      identificador do produto a ser atualizado
     * @return retorna true se a edição foi bem-sucedida, false caso contrário
     */
    public boolean editarProduto(Produto produto, int id) {
        return dao.editarProduto(produto);
    }

    /**
     * Remove um produto do banco de dados.
     *
     * @param id parametro de identificador do produto a ser removido
     * @return retorna true se o produto foi removido, false caso contrário
     */
    public boolean removerProduto(int id) {
        return dao.removerProduto(id);
    }

    /**
     * Busca um produto no banco de dados pelo ID.
     *
     * @param id parametro de identificador do produto
     * @return retorna objeto Produto correspondente ao ID ou null se não encontrado
     */
    public Produto buscarProdutoPorId(int id) {
        return dao.buscarProdutoPorId(id);
    }

    /**
     * Lista todos os produtos cadastrados no banco de dados.
     *
     * @return retorna lista de produtos
     */
    public List<Produto> listarProdutos() {
        return dao.listarProdutos();
    }

    /**
     * Gera um relatório de produtos com quantidade abaixo de um mínimo informado.
     *
     * @param minimo parametro de quantidade mínima para verificar estoque baixo
     * @return retorna lista de produtos em falta
     */
    public List<Produto> gerarRelatorioProdutosEmFalta(int minimo) {
        return dao.gerarRelatorioProdutosEmFalta(minimo);
    }

    /**
     * Salva os produtos em arquivo local.
     *
     * @param caminho parametro caminho do arquivo onde os dados serão salvos
     */
    public void salvarDadosEmArquivo(String caminho) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminho))) {
            for (Produto p : estoque.getProdutos()) {
                writer.write(p.getId() + ";" + p.getNome() + ";" + p.getQuantidade() + ";" + p.getPreco());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Carrega os dados de produtos de um arquivo local para a memória.
     *
     * @param caminho parametro caminho do arquivo de onde os dados serão carregados
     */
    public void carregarDadosDoArquivo(String caminho) {
        estoque.getProdutos().clear(); // evita duplicados
        try (BufferedReader reader = new BufferedReader(new FileReader(caminho))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");
                int id = Integer.parseInt(partes[0]);
                String nome = partes[1];
                int quantidade = Integer.parseInt(partes[2]);
                double preco = Double.parseDouble(partes[3]);
                estoque.adicionarProduto(new Produto(id, nome, quantidade, preco));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Cadastra um novo produto no estoque em memória, validando ID e valores.
     *
     * @param p parametro de objeto Produto a ser cadastrado
     */
    public void cadastrarProduto(Produto p) {
        // ID duplicado
        for (Produto prod : estoque.getProdutos()) {
            if (prod.getId() == p.getId()) {
                System.out.println("Erro: já existe produto com esse ID!");
                return;
            }
        }

        // Quantidade ou preço negativos
        if (p.getQuantidade() < 0 || p.getPreco() < 0) {
            System.out.println("Erro: quantidade e preço não podem ser negativos!");
            return;
        }

        estoque.adicionarProduto(p);
        System.out.println("Produto cadastrado com sucesso!");
    }

    /**
     * Edita um produto no estoque em memória.
     *
     * @param novoProduto produto atualizado que substituirá o existente
     */
    public void editarProduto(Produto novoProduto) {
        for (int i = 0; i < estoque.getProdutos().size(); i++) {
            if (estoque.getProdutos().get(i).getId() == novoProduto.getId()) {
                estoque.getProdutos().set(i, novoProduto);
                System.out.println("Produto atualizado com sucesso!");
                return;
            }
        }
        System.out.println("Produto não encontrado.");
    }
}
