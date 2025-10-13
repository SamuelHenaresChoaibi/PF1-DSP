package sons;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Son3 {
    static void main(String[] args) {
        if(args.length < 2){
            System.err.println("Error: falta la ruta del archivo o la palabra clave");
            return;
        }

        String filePath = args[0];
        String keyword = args[1];
        int count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            System.out.println("Líneas encontradas:");
            System.out.println("-------------------");
            while ((line = reader.readLine()) != null) {
                if (line.contains(keyword)) {
                    System.out.println(line);
                    int index = 0;
                    while ((index = line.indexOf(keyword, index)) != -1) {
                        count++;
                        index += keyword.length();
                    }
                }
            }
            System.out.println("-------------------");
            System.out.println("Recuento total de la palabra \"" + keyword + "\": " + count);
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
