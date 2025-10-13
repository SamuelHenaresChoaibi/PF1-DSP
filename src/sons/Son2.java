package sons;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Son2 {
    static void main(String[] args) {
        if(args.length < 1){
            System.err.println("Error: No se ha proporcionado la ruta del directorio.");
            return;
        }

        String directoryPath = args[0];

        try {
            Process process = Runtime.getRuntime().exec("cmd /c dir \"" + directoryPath + "\"");
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
            while ((line = errorReader.readLine()) != null) {
                System.err.println(line);
            }

            reader.close();
            errorReader.close();
            process.waitFor();

        } catch (Exception e) {
            System.err.println("Error al obtener la información del sistema: " + e.getMessage());
        }
    }
}
