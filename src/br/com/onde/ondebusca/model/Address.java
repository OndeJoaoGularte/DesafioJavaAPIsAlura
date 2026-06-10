package br.com.onde.ondebusca.model;

public record Address(String cep, String logradouro, String complemento,
                     String localidade, String uf) {

}
