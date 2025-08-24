package br.com.miguelsilva.estoque.main;

// importações

import br.com.miguelsilva.estoque.view.Menu;

/**
 * Classe principal do sistema de gestão de estoque.
 * Responsável por iniciar a aplicação, exibindo o menu principal para o usuário.
 */
public class App {

    /**
     * Método principal que inicia a aplicação.
     * Cria uma instância do {@link Menu} e exibe o menu interativo.
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        new Menu().exibirMenu();
    }
}



