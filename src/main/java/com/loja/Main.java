package com.loja;

import com.loja.model.Produto;
import com.loja.service.ImporterService;
import com.loja.service.ProductService;
import com.loja.util.HibernateUtil;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        ImporterService importer = new ImporterService();
        ProductService productService = new ProductService();

        // 1. Lê o CSV
        List<Produto> produtos = importer.readFromCSV("productos.csv");
        System.out.println("Produtos lidos do CSV: " + produtos.size());

        // 2. Insere no banco
        productService.insertAll(produtos);

        // 3. Testa findLowStock (stock abaixo de 20)
        System.out.println("\n--- Produtos com stock < 20 ---");
        List<Produto> lowStock = productService.findLowStock(20);
        lowStock.forEach(System.out::println);

        // 4. Testa priceIn (entre 10 e 100 euros)
        System.out.println("\n--- Produtos com preço entre 10 e 100 ---");
        List<Produto> porPreco = productService.priceIn(10.0, 100.0);
        porPreco.forEach(System.out::println);

        HibernateUtil.shutdown();
    }
}