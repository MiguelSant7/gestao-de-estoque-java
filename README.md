# [![My Skills](https://skillicons.dev/icons?i=java)](https://skillicons.dev)  Sistema de Gestão de Estoque
Projeto de aprendizado em Java seguindo a arquitetura **MVC**, com persistência em **arquivo** ou **MySQL**, para gerenciar produtos em um estoque.

---

## ✨ Funcionalidades
- Cadastrar, editar e remover produtos
- Listar todos os produtos
- Relatório de produtos em falta (quantidade abaixo do mínimo)
- Persistência de dados em arquivo (`produtos.txt`) ou banco de dados MySQL
- Validação de dados (ID duplicado, quantidade/preço negativos)

---

## 🛠 Tecnologias

- Java 17
- MySQL (via JDBC)
- Maven (gerenciamento de dependências)
- Arquitetura MVC
- IDE: IntelliJ IDEA

---

## Como executar

1. Clone o repositório:

```bash
git clone https://github.com/seu-usuario/nome-do-repositorio.git
```

## [![My Skills](https://skillicons.dev/icons?i=mysql)](https://skillicons.dev)Utilizando MySQL:
Crie o banco de dados:
```bash
CREATE DATABASE estoque_db;
```

Crie a tabela produtos:

``` bash
CREATE TABLE produtos (
    id INT PRIMARY KEY,
    nome VARCHAR(100),
    quantidade INT,
    preco DECIMAL(10,2)
);
```

## Crie um arquivo chamado config.properties na raiz do projeto e configure a conexão:
``` bash
db.url=jdbc:mysql://localhost:3306/NOME_DO_ARQUIVO
db.user=USUARIO
db.password=SENHA
```

## ⚡ Execute o projeto: Abra no **IntelliJ IDEA** (ou outra IDE de sua escolha) e rode a classe **App.java** para iniciar o sistema!
