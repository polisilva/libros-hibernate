

import com.libro.model.Libro;
import com.libro.service.ImporterService;
import com.libro.service.LibroService;
import com.libro.util.HibernateUtil;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ImporterService importer = new ImporterService();
        LibroService librotService = new LibroService();

        List<Libro> libro = importer.readFromCSV("libro.csv");
        System.out.println("Libros lidos: " + libro.size());

        LibroService.insertAll(libro);

        System.out.println("\n--- Stock < 20 ---");
        LibroService.findLowStock(20).forEach(System.out::println);

        System.out.println("\n--- Preço entre 10 e 100 ---");
        LibroService.priceIn(10.0, 100.0).forEach(System.out::println);

        HibernateUtil.shutdown();
    }
}
