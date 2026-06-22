package com.loja.service;

import com.loja.model.Produto;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class ImporterService {

    public List<Produto> readFromCSV(String filename) {
        List<Produto> produtos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String linha;
            boolean primeiraLinha = true;

            while ((linha = br.readLine()) != null) {
                // Pula o cabeçalho
                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue;
                }

                String[] campos = linha.split(";");

                String nome = campos[0].trim();
                Double preco = Double.parseDouble(campos[1].trim());
                Integer stock = Integer.parseInt(campos[2].trim());
                String categoria = campos[3].trim();

                produtos.add(new Produto(nome, preco, stock, categoria));
            }

        } catch (Exception e) {
            System.err.println("Erro ao ler CSV: " + e.getMessage());
        }

        return produtos;
    }
}