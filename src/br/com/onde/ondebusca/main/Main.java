package br.com.onde.ondebusca.main;

import br.com.onde.ondebusca.model.Address;
import br.com.onde.ondebusca.model.ArchiveGenerator;
import br.com.onde.ondebusca.model.ConsultCep;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsultCep consultCep = new ConsultCep();

        System.out.println("Digite um número de CEP para consulta:");
        var cep = scanner.nextLine();

        try {
            Address newAddress = consultCep.searchAddress(cep);
            System.out.println(newAddress);
            ArchiveGenerator generator = new ArchiveGenerator();
            generator.saveJson(newAddress);
        } catch (RuntimeException | IOException e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando a aplicação");
        }
    }
}