package sons;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

public class Son3 {
    static void main(String[] args) {
        if(args.length < 2){
            System.err.println("Error: falta la ruta del archivo o la palabra clave");
            return;
        }

        String filePath = args[0];
        File file = new File(filePath);

        if(!file.exists()){
            System.err.println("No se ha encontrado ningún archivo con la ruta \"" + filePath + "\"");
            return;
        }

        String keyword = args[1];
        String command = "cmd /c findstr \"" + keyword + "\" \"" + file.getAbsolutePath() + "\"";
        int count = 0;

        try {
            Process process = Runtime.getRuntime().exec(command);
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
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
            process.waitFor();
        } catch (IOException | InterruptedException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
