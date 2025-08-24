package br.com.miguelsilva.estoque.model;

/**
 * Classe que representa um produto no estoque.
 * Contém informações básicas como ID, nome, quantidade e preço.
 */
public class Produto {
    private int id;
    private String nome;
    private int quantidade;
    private double preco;

    /**
     * Construtor da classe Produto.
     *
     * @param id         parametro do identificador único do produto
     * @param nome       parametro do nome do produto
     * @param quantidade parametro de quantidade em estoque
     * @param preco      parametro de preço unitário do produto
     */
    public Produto(int id, String nome, int quantidade, double preco) {
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.preco = preco;
    }


    // Getters e Setters

    /**
     * retorna ID do produto
     *
     * @return id do produto
     */
    public int getId() {
        return id;
    }

    /**
     * retorna nome do produto
     *
     * @return nome do produto
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna a quantidade totaol do produto em estoque
     *
     * @return quantidade
     */
    public int getQuantidade() {
        return quantidade;
    }

    /**
     * Retorna o preço unitário do produto
     *
     * @return preco
     */
    public double getPreco() {
        return preco;
    }

    /**
     * Define o ID do produto
     *
     * @param id novo identificador
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Define nome do produto
     *
     * @param nome do produto
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Define quantidade de cada produto
     *
     * @param quantidade do produto
     */
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    /**
     * Define preço unitário de cada produto
     *
     * @param preco do produto
     */
    public void setPreco(double preco) {
        this.preco = preco;
    }

    /**
     * Representação em String do produto, formatando o preço com duas casas decimais.
     *
     * @return retorna string formatada com os detalhes do produto
     */
    @Override
    public String toString() {
        return String.format("Produto [ID=%d, Nome=%s, Quantidade=%d, Preço=R$ %.2f]",
                id, nome, quantidade, preco);
    }
}
