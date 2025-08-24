package br.com.miguelsilva.estoque.model;

// importações

import java.util.*;

/**
 * Classe que representa o estoque deprodutos em memória.
 *
 * Responsável por armazenar, buscar, editar e remover produtos, além de gerar relatórios.
 */
public class Estoque {
    private List<Produto> produtos = new ArrayList<>();

    /**
     * Adiciona um produto ao estoque.
     *
     * @param produto parametro de objeto Produto a ser adicionado
     */
    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    /**
     * Atualiza um produto existente no estoque com base no ID.
     *
     * @param id          parametro identificador do produto a ser atualizado
     * @param novoProduto parametro de objeto Produto com os novos dados
     * @return retorna true se o produto foi encontrado e atualizado, false caso contrário
     */
    public boolean editarProduto(int id, Produto novoProduto) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getId() == id) {
                produtos.set(i, novoProduto);
                return true;
            }
        }
        return false;
    }

    /**
     * Remove um produto do estoque com base no ID.
     *
     * @param id parametro identificador do produto a ser removido
     * @return retorna true se o produto foi removido, false caso contrário
     */
    public boolean removerProduto(int id) {
        return produtos.removeIf(p -> p.getId() == id);
    }

    /**
     * Busca um produto no estoque pelo ID.
     *
     * @param id parametro identificador do produto
     * @return retorna objeto Produto correspondente ou null se não encontrado
     */
    public Produto buscarProdutoPorId(int id) {
        return produtos.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    /**
     * Gera um relatório de produtos cuja quantidade esteja abaixo de um mínimo definido.
     *
     * @param minimo parametro quantidade mínima esperada
     * @return retorna lista de produtos em falta
     */
    public List<Produto> gerarRelatorioProdutosEmFalta(int minimo) {
        List<Produto> emFalta = new ArrayList<>();
        for (Produto p : produtos) {
            if (p.getQuantidade() < minimo) emFalta.add(p);
        }
        return emFalta;
    }

    /**
     * Retorna todos os produtos do estoque.
     *
     * @return retorna lista de produtos
     */
    public List<Produto> getProdutos() {
        return produtos;
    }
}