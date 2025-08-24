package br.com.miguelsilva.estoque.dao;

// Importações para manipulação de arquivos, propriedades e conexão com banco de dados
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Classe responsável por gerenciar a conexão com o banco de dados.
 * Lê as configurações do arquivo config.properties e retorna um objeto Connection.
 */
public class Conexao {
    public static Connection getConnection() {
        try {
            Properties prop = new Properties();

            // carrega arquivo contendo as configurações de usuario, senha e url
            try (FileInputStream fis = new FileInputStream("config.properties")){
                prop.load(fis);
            }
            // Recupera usuário, senha e URL do banco
            String user = prop.getProperty("db.user");
            String password = prop.getProperty("db.password");
            String url = prop.getProperty("db.url");

            // retorna a conexão
            return DriverManager.getConnection(url, user, password);

            // Retorna mensagem caso não tenha conexão
        } catch (IOException | SQLException e) {
            throw new RuntimeException("Erro na conexão com o banco: " + e.getMessage());
        }
    }
}

