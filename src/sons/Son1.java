package sons;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Son1 {
    static void main() {
        try {
            Process process;
            process = Runtime.getRuntime().exec("systeminfo");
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
