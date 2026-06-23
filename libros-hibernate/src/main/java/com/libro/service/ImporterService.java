package com.libro.service;

import com.libro.model.Libro;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class ImporterService {

    public List<Libro> readFromCSV(String filename) {
        List<Libro> libro = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String linha;
            boolean primeiraLinha = true;
            while ((linha = br.readLine()) != null) {
                if (primeiraLinha) { primeiraLinha = false; continue; }
                String[] campos = linha.split(";");
                String titulo = campos[0].trim();
                Double autor = Double.parseDouble(campos[1].trim());
                Integer isbn = Integer.parseInt(campos[2].trim());
                String anio_publicacion = campos[3].trim();
                libro.add(new Libro(titulo, autor, isbn, anio_publicacion));
            }
        } catch (Exception e) {
            System.err.println("Erro ao ler CSV: " + e.getMessage());
        }
        return libro;
    }
}
