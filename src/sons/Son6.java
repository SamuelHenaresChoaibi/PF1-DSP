package sons;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Son6 {
    static void main(String[] args) {
        try {
            Process process;
            if(args.length == 1){
                String wordFilter = args[0];
                process = Runtime.getRuntime().exec("cmd /c tasklist | findstr /i " + wordFilter);
                System.out.println("\nNombre de imagen               PID Nombre de sesión N.º de ses. Uso de memoria");
                System.out.println("========================= ======== ================ =========== ============");

            } else {
                process = Runtime.getRuntime().exec("cmd /c tasklist");
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();
            process.waitFor();

        } catch (Exception e) {
            System.err.println("Error al obtener la información del sistema: " + e.getMessage());
        }
    }
}
