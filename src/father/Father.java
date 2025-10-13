package father;

import java.io.File;
import java.util.Scanner;

public class Father {
    public static void showSystemInfo() {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "java", "-jar", "out/artifacts/Son1_jar/Son1.jar"
            );
            pb.inheritIO();
            Process process = pb.start();
            process.waitFor();
        } catch (Exception e) {
            System.out.println("Error al ejecutar el proceso Son1: " + e.getMessage());
        }
    }

    public static void listFilesDirectory(){
        Scanner scan = new Scanner(System.in);
        System.out.print("Introduce la ruta del directorio: ");
        String directoryPath = scan.nextLine();
        File directory = new File(directoryPath);

        if(!directory.exists() || !directory.isDirectory()){
             System.err.println("Error: La ruta " + directoryPath + " no es correcta o no es un directorio.");
             return;
         }

        try {
            ProcessBuilder pb = new ProcessBuilder("java", "-jar", "out/artifacts/Son2_jar/Son2.jar", directoryPath);
            pb.inheritIO();
            Process process = pb.start();
            process.waitFor();
        } catch (Exception e) {
            System.out.println("Error al ejecutar el proceso Son2: " + e.getMessage());
        }
    }
}
