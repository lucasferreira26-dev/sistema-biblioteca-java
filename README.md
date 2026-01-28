# 📚 Sistema de Biblioteca (Console - Java)

Projeto desenvolvido com foco na aplicação prática dos principais conceitos de Programação Orientada a Objetos (POO) em Java.

O sistema simula o gerenciamento de uma biblioteca, permitindo cadastro de usuários e itens, realização de empréstimos, devoluções e controle de regras de negócio.

---

## 🚀 Funcionalidades

- ✅ Cadastro de usuários (Aluno e Professor)
- ✅ Cadastro de itens (Livro e Revista)
- ✅ Listagem de usuários e itens
- ✅ Busca de usuário por matrícula
- ✅ Busca de item por ID
- ✅ Realização de empréstimo
- ✅ Realização de devolução
- ✅ Controle de disponibilidade de itens
- ✅ Tratamento de exceções personalizadas
- ✅ Proteção contra InputMismatchException (entrada inválida no console)

---

## 🧠 Conceitos de POO Aplicados

- Encapsulamento
- Herança
- Polimorfismo
- Classes Abstratas
- Interfaces
- Cast
- Sobrescrita de métodos
- Tratamento de exceções personalizadas
- Arquitetura em camadas (Model, Service e UI)

---

## 🏗️ Arquitetura do Projeto

O projeto foi estruturado em camadas, inspirado no padrão MVC:


### 📦 Model
- Usuario (Aluno e Professor)
- ItemBiblioteca (Livro e Revista)
- Emprestimo

### ⚙️ Service
- BibliotecaService
- EmprestimoService

### 🖥️ UI
- Interface via console com menus interativos
- Tratamento de erros e validação de entrada

---

## ⚠️ Tratamento de Exceções

O sistema possui exceções personalizadas como:

- ItemIndisponivelException
- UsuarioInvalidoException
- NaoPossuiEmprestimosAtivos
- ImpossivelRealizarEmprestimoOuDevolucao

Além de tratamento de:
- InputMismatchException (entrada inválida)

---

## 🎯 Objetivo do Projeto

Este projeto foi desenvolvido com o objetivo de consolidar conhecimentos em Programação Orientada a Objetos e boas práticas de organização de código.

Ele foi pensado para ser evoluído futuramente com:

- 🔹 Persistência em banco de dados
- 🔹 Interface gráfica (JavaFX ou Swing)
- 🔹 API REST com Spring Boot

---

## 🛠️ Tecnologias Utilizadas

- Java 17+
- Programação Orientada a Objetos
- Estrutura em camadas
- Console Application

---

## 👨‍💻 Autor

Pedro Lucas Ferreira de Sousa

---

## 📌 Como Executar

1. Clone o repositório
2. Abra o projeto em sua IDE (Eclipse ou IntelliJ)
3. Execute a classe `Main`
4. Interaja pelo menu do console
