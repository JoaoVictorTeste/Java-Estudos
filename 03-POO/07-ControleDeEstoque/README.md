# 07 - Controle de Estoque

Projeto desenvolvido durante meus estudos de Java, com o objetivo de praticar Programação Orientada a Objetos (POO), manipulação de listas e gerenciamento de estoque de produtos.

## 🎯 Objetivo

Desenvolver um sistema de controle de estoque que permita cadastrar produtos, consultar informações, registrar entradas e saídas de mercadorias e atualizar preços.

## 🛠️ Tecnologias utilizadas

- Java
- JOptionPane
- ArrayList

## ⚙️ Funcionalidades

### 📦 Cadastro de produtos
- Cadastrar produtos com nome, descrição, preço e quantidade inicial.
- Armazenar os produtos em uma lista.

### 📋 Consulta de produtos
- Listar todos os produtos cadastrados.
- Exibir nome, descrição, preço e quantidade em estoque.
- Identificar produtos com estoque baixo.

### 📥 Entrada de produtos
- Buscar produtos pelo nome.
- Registrar novas quantidades no estoque.
- Atualizar o preço do produto quando necessário.

### 📤 Saída de produtos
- Buscar produtos cadastrados.
- Registrar a retirada de quantidades do estoque.
- Verificar se a quantidade solicitada está disponível.
- Alertar sobre situações de estoque baixo.

## 📚 Conceitos praticados

- Programação Orientada a Objetos (POO).
- Criação de classes e objetos.
- Encapsulamento (`private`).
- Construtores.
- Uso de `this`.
- Getters e setters.
- ArrayList para armazenar produtos.
- Laços de repetição (`for` e `do/while`).
- Estruturas condicionais (`if/else` e `switch/case`).
- Métodos com parâmetros e retorno.
- Variáveis booleanas.
- Constantes (`static final`).
- Operador ternário.
- Busca e atualização de objetos em listas.
- Entrada e saída de dados com JOptionPane.

## 📂 Estrutura do projeto

- `Main.java`: controla o menu e as operações de cadastro, consulta, entrada e saída de produtos.
- `CadastramentoDeProdutos.java`: representa os produtos e controla seus dados, preços e quantidades em estoque.

## 💡 Aprendizado

Neste projeto, pratiquei a criação de um sistema de controle de estoque utilizando classes, objetos e ArrayList.

Aprendi a localizar produtos dentro de uma lista, atualizar seus atributos por meio de setters e controlar a quantidade disponível utilizando operações matemáticas.

Também pratiquei a criação de uma constante para definir o limite mínimo de estoque e métodos para verificar quando um produto precisa de atenção.

---

**Status:** Concluído.