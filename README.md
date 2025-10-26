# 🛒 Controle de Compras no Mercado — Java

## 📘 Descrição
Este projeto é um **sistema simples em Java** que simula o uso de um **cartão de crédito** para gerenciar compras de supermercado.  
O programa permite **adicionar, listar e remover compras**, além de controlar o **saldo disponível no cartão**.  

Ele foi criado com foco em **praticar conceitos fundamentais de Java**, como:
- Programação Orientada a Objetos (POO)
- Estruturas de controle (`while`, `switch`)
- Coleções (`ArrayList`)
- Métodos, construtores, getters e setters
- Entrada de dados com `Scanner`

---

## 💡 Funcionalidades

✅ **Adicionar compras**  
Permite registrar uma compra informando o nome e o valor.  
O sistema verifica se o valor é menor ou igual ao saldo disponível no cartão.

✅ **Listar todas as compras**  
Mostra todos os itens comprados e o saldo restante do cartão.

✅ **Remover compras**  
Permite remover uma compra pelo nome, devolvendo o valor ao limite disponível.

✅ **Controle de saldo**  
A cada compra, o valor é subtraído do saldo, e ao remover, o saldo é reajustado.

✅ **Menu interativo**  
Interface via terminal com opções claras e loop contínuo até o usuário escolher sair.

---

## 🧩 Estrutura do Projeto

O sistema é composto por **três classes principais**:

### `Compra.java`
Representa uma compra individual, com os atributos:
- `descricao` → nome do produto
- `valor` → preço da compra

Métodos:
- Getters e Setters
- `toString()` para exibir a compra no formato `nome | R$ valor`

---

### `CartaoDeCredito.java`
Gerencia o cartão e as compras realizadas.

Atributos:
- `limite` → valor máximo do cartão  
- `saldo` → quanto ainda está disponível  
- `compras` → lista de objetos `Compra`

Métodos:
- `adicionarCompra(Compra compra)` → adiciona uma nova compra se houver saldo  
- `removerCompra(String descricao)` → remove a compra e devolve o valor  
- `getSaldo()` → retorna o saldo atual  
- `getCompras()` → retorna a lista de compras

---

### `ComprasMercado.java`
Classe principal que contém o **método `main`**, responsável pela interação com o usuário.

- Exibe o **menu principal**
- Lê as entradas via `Scanner`
- Chama os métodos do cartão para gerenciar as compras
- Controla o fluxo do programa com `while` e `switch`

---
