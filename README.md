# Java Console Calculator

Este projeto consiste em uma aplicação de linha de comando (CLI) desenvolvida em Java. O foco principal é a construção de uma base sólida para desenvolvimento, lidando de forma eficiente com a entrada de dados do usuário, processamento de variáveis numéricas e formatação de saída no console.

## Funcionalidades e Estrutura

O sistema implementa o fluxo básico de entrada, processamento e saída (Input/Process/Output):
* **Captura de Dados:** Utilização da classe `Scanner` para receber múltiplos valores numéricos em sequência diretamente do terminal.
* **Processamento Aritmético:** Execução simultânea das quatro operações matemáticas fundamentais (soma, subtração, multiplicação e divisão) utilizando o tipo primitivo `double` para garantir precisão em cálculos com casas decimais.
* **Formatação de Saída:** Uso do método `System.out.printf` para apresentar os resultados de forma limpa e padronizada, limitando a visualização a duas casas decimais.
* **Gerenciamento de Recursos:** Encerramento adequado da instância do `Scanner` após a execução para evitar vazamento de recursos (resource leak).

## Tecnologias Utilizadas
* Java

---
*Projeto desenvolvido como prática estrutural para manipulação de I/O (Input/Output) e operadores matemáticos em Java.*
