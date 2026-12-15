# 05 - Animais

Projeto desenvolvido durante meus estudos de Java, com o objetivo de praticar conceitos de Programação Orientada a Objetos (POO), principalmente herança e polimorfismo.

## 🎯 Objetivo

Desenvolver um pequeno sistema que representa diferentes tipos de animais, utilizando uma classe principal `Animal` e classes específicas para `Cachorro` e `Gato`.

## 🛠️ Tecnologias utilizadas

- Java
- ArrayList

## ⚙️ Funcionalidades

- Criar objetos do tipo Cachorro e Gato.
- Armazenar diferentes animais em uma mesma lista.
- Exibir o nome de cada animal.
- Exibir o som correspondente a cada animal.
- Utilizar métodos sobrescritos para apresentar comportamentos diferentes.

## 📚 Conceitos praticados

- Programação Orientada a Objetos (POO).
- Herança (`extends`).
- Encapsulamento (`private`).
- Construtores.
- Uso de `super()`.
- Getters.
- Sobrescrita de métodos (`@Override`).
- Polimorfismo.
- ArrayList para armazenar objetos.
- Laço de repetição `for-each`.

## 📂 Estrutura do projeto

- `Main.java`: cria os animais, armazena na lista e exibe seus dados.
- `Animal.java`: classe principal que contém o nome e os métodos compartilhados.
- `Cachorro.java`: herda de Animal e implementa o som do cachorro, além de armazenar sua raça.
- `Gato.java`: herda de Animal e implementa o som do gato.

## 💡 Aprendizado

Neste projeto, pratiquei como utilizar herança para reaproveitar atributos e métodos de uma classe principal.

Também aprendi como o polimorfismo permite trabalhar com diferentes objetos por meio de um mesmo tipo, fazendo com que cada um execute sua própria versão de um método.

O uso de `@Override`, `extends` e `super()` ajudou a entender melhor como as classes podem compartilhar características e apresentar comportamentos diferentes.

---

**Status:** Concluído.