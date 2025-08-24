package br.com.miguelsilva.estoque.dao;

// Importações

import br.com.miguelsilva.estoque.model.Produto;

import java.sql.PreparedStatement;
import java.sql.*;
import java.util.*;

/**
 * Classe responsável por realizar operações de CRUD (Create, Read, Update, Delete)
 * e relatórios no banco de dados para objetos do tipo {@link Produto}.
 * Essa camada abstrai o acesso ao banco, centralizando as consultas SQL.
 */
public class ProdutoDAO {

    /**
     * Insere um novo produto no banco de dados.
     *
     * @param p Parametro de produto a ser adicionado.
     */
    public void adicionarProduto(Produto p) {
        String sql = "INSERT INTO produtos (id, nome, quantidade, preco) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, p.getId());
            stmt.setString(2, p.getNome());
            stmt.setInt(3, p.getQuantidade());
            stmt.setDouble(4, p.getPreco());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Atualiza os dados de um produto existente no banco.
     *
     * @param p Parametro de produto com os novos dados.
     * @return Retorna true se a atualização foi bem-sucedida, false caso contrário.
     */
    public boolean editarProduto(Produto p) {
        String sql = "UPDATE produtos SET nome=?, quantidade=?, preco=? WHERE id=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNome());
            stmt.setInt(2, p.getQuantidade());
            stmt.setDouble(3, p.getPreco());
            stmt.setInt(4, p.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Remove um produto do banco a partir do seu ID.
     *
     * @param id Parametro id (Identificador do produto).
     * @return Retorna true se a remoção foi bem-sucedida, false caso contrário.
     */
    public boolean removerProduto(int id) {
        String sql = "DELETE FROM produtos WHERE id=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Busca um produto no banco a partir do ID.
     *
     * @param id Parametro id(Identificador do produto).
     * @return Produto || null se não existir.
     */
    public Produto buscarProdutoPorId(int id) {
        String sql = "SELECT * FROM produtos WHERE id=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Produto(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("quantidade"),
                        rs.getDouble("preco")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Lista todos os produtos cadastrados no banco.
     *
     * @return Lista de produtos.
     */
    public List<Produto> listarProdutos() {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT * FROM produtos";
        try (Connection conn = Conexao.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Produto(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("quantidade"),
                        rs.getDouble("preco")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    /**
     * Gera um relatório de produtos cuja quantidade esteja abaixo de um limite mínimo.
     *
     * @param minimo Parametro de quantidade mínima esperada em estoque.
     * @return Retorna Lista de produtos em falta.
     */
    public List<Produto> gerarRelatorioProdutosEmFalta(int minimo) {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE quantidade < ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, minimo);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                lista.add(new Produto(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("quantidade"),
                        rs.getDouble("preco")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
