# 06 - Sistema de Biblioteca

Projeto desenvolvido durante meus estudos de Java, com o objetivo de praticar Programação Orientada a Objetos (POO), manipulação de listas e construção de um sistema de gerenciamento de biblioteca.

## 🎯 Objetivo

Desenvolver um sistema de biblioteca onde usuários podem criar uma conta, realizar login, cadastrar livros, consultar os livros disponíveis e controlar empréstimos e devoluções.

## 🛠️ Tecnologias utilizadas

- Java
- JOptionPane
- ArrayList

## ⚙️ Funcionalidades

### 👤 Cadastro e Login
- Cadastro de usuários com nome, email e senha.
- Login utilizando email e senha.
- Verificação dos dados de acesso.

### 📚 Gerenciamento de livros
- Cadastrar livros com nome, autor, quantidade de páginas e tipo.
- Listar todos os livros cadastrados.
- Consultar o status de cada livro.

### 🔄 Empréstimos e devoluções
- Buscar livros pelo nome.
- Realizar empréstimo de livros disponíveis.
- Impedir o empréstimo de livros que já estão emprestados.
- Realizar a devolução de livros.
- Atualizar automaticamente o status entre disponível e emprestado.

## 📚 Conceitos praticados

- Programação Orientada a Objetos (POO).
- Criação de classes e objetos.
- Encapsulamento (`private`).
- Construtores.
- Uso de `this`.
- Getters e setters.
- ArrayList para armazenar usuários e livros.
- Laços de repetição (`for` e `do/while`).
- Estruturas condicionais (`if/else` e `switch/case`).
- Métodos com parâmetros e retorno.
- Variáveis booleanas.
- Operador ternário.
- Entrada e saída de dados com JOptionPane.
- Busca e manipulação de objetos em listas.

## 📂 Estrutura do projeto

- `Main.java`: controla os menus, cadastro, login e operações da biblioteca.
- `CadastramentoDeLivros.java`: representa os livros e controla suas informações e status de empréstimo.
- `CadastramentoDeUsuarios.java`: armazena os dados dos usuários cadastrados.

## 💡 Aprendizado

Neste projeto, pratiquei a construção de um sistema mais completo utilizando diferentes classes e listas de objetos.

Aprendi a controlar o estado de um objeto utilizando variáveis booleanas, realizar buscas dentro de um ArrayList e atualizar informações por meio de getters e setters.

Também pratiquei a criação de menus interativos com JOptionPane, além de integrar cadastro, login e gerenciamento de livros em um único programa.

---

**Status:** Concluído.