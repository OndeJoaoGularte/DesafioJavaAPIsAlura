# 🔍 Buscador de CEP (Desafio Alura)

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![Curso](https://img.shields.io/badge/Alura-Consumindo%20API%20e%20Gravando%20Arquivos-blueviolet)
![Status](https://img.shields.io/badge/Status-Conclu%C3%ADdo-success)

Este projeto foi desenvolvido como um desafio prático ao final do quarto curso de Java da Alura, o curso "Java: consumindo API, gravando arquivos e lidando com erros". O intuito é a criação de uma aplicação que consome uma API externa para buscar endereços a partir de um código postal (CEP) e, após isso, salvar o resultado em um arquivo local em formato JSON.

é implementar um terminal simples que simula o funcionamento de um cartão de crédito, permitindo realizar compras, abater do limite disponível e gerar um extrato ordenado pelo valor ao final.

---

## 🎯 Objetivo do Projeto

O projeto tem como objetivo principal introduzir a comunicação entre uma aplicação Java e APIs externas. Realizando requisições HTTP, lidando com respostas em formato JSON, manipulando esses dados para objetos Java e manipulando a escrita de arquivos no sistema.

---

## 🚀 Funcionalidades

O sistema oferece as seguintes capacidades integradas:

1. **Busca de Endereços:** Recebe o número de CEP enviado pelo usuário e realiza uma requisição para a API pública do ViaCEP.
2. **Desserialização de Dados:** Converte a resposta JSON da API diretamente para um objeto Java (utilizando a estrutura `Record`).
3. **Geração de Arquivo JSON:** Extrai os dados do endereço formatado e cria automaticamente um novo arquivo `.json` no diretório do projeto, nomeado com o número do CEP consultado.
4. **Tratamento de Exceções:** Captura e lida com possíveis erros de conexão ou formatação durante a requisição, impedindo que o programa termine de forma abrupta.

---

## 🛠️ Tecnologias Utilizadas

* **Java (JDK 25):** Linguagem de programação utilizada para a construção do projeto.
* **IntelliJ IDEA:** Ambiente de Desenvolvimento Integrado (IDE) utilizado para a escrita, compilação e execução do código.
* **ViaCEP API:** API REST pública e gratuita utilizada para a consulta de códigos postais.
* **Biblioteca Gson (Google):** Biblioteca externa adicionada ao projeto para realizar a serialização e desserialização de arquivos JSON de forma automatizada.

---

## 🧠 Conceitos Aplicados

* **Requisições HTTP (`HttpClient`):** Utilização das classes modernas `HttpClient`, `HttpRequest` e `HttpResponse` para criar e enviar requisições do tipo GET para a web.
* **Manipulação de JSON (`Gson`):** Uso do `GsonBuilder` com a opção `setPrettyPrinting` para formatar os arquivos de saída, e do método `fromJson()` para popular os objetos instanciados.
* **Records em Java:** Utilização da estrutura `record` (`Address`) para criar classes focadas exclusivamente em carregar dados (Data Transfer Objects - DTOs) de forma imutável e com código menos verboso.
* **Escrita de Arquivos (I/O):** Aplicação da classe `FileWriter` para gerar e escrever dados no disco rígido.
* **Tratamento de Exceções (`try/catch`):** Isolamento de blocos de código propensos a erros de rede ou de leitura (como `IOException`) dentro de blocos `try-catch`, com o lançamento de uma `RuntimeException` personalizada em caso de falha na consulta.
