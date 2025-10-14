package father;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Father {
    private static final List<Process> activeSons = new ArrayList<>();

    //Ejercicio 1
    public static void showSystemInfo() {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "java", "-jar", "out/artifacts/Son1_jar/Son1.jar"
            );
            pb.inheritIO();
            Process process = pb.start();
            addSon(process);
            process.waitFor();
            removeSon(process);
        } catch (Exception e) {
            System.out.println("Error al ejecutar el proceso 'Son1': " + e.getMessage());
        }
    }

    //Ejercicio 2
    public static void listFilesDirectory() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Introduce la ruta del directorio: ");
        String directoryPath = scan.nextLine();
        File directory = new File(directoryPath);

        if (!directory.exists() || !directory.isDirectory()) {
            System.err.println("Error: La ruta \"" + directoryPath + "\" no es correcta o no es un directorio.");
            return;
        }

        try {
            ProcessBuilder pb = new ProcessBuilder("java", "-jar", "out/artifacts/Son2_jar/Son2.jar", directoryPath);
            pb.inheritIO();
            Process process = pb.start();
            addSon(process);
            process.waitFor();
            removeSon(process);
        } catch (Exception e) {
            System.out.println("Error al ejecutar el proceso 'Son2': " + e.getMessage());
        }
    }

    //Ejercicio 3
    public static void searchInFile() {
        Scanner scan = new Scanner(System.in);
        String filePath, keyword = "";
        System.out.print("Introduzca la ruta del archivo: ");
        filePath = scan.nextLine();
        File file = new File(filePath);

        if (!file.exists() || !file.isFile()) {
            System.err.println("Error: la ruta \"" + filePath + "\" no es correcta o no es un archivo");
            return;
        }

        while (keyword.isBlank()) {
            System.out.print("Introduzca la palabra clave (keyword): ");
            keyword = scan.nextLine().trim();
            if (keyword.trim().isEmpty()) {
                System.err.println("Error: la palabra clave no puede estar vacía");
                keyword = "";
            }
        }

        try {
            ProcessBuilder pb = new ProcessBuilder("java", "-jar", "out/artifacts/Son3_jar/Son3.jar", filePath, keyword);
            pb.inheritIO();
            Process process = pb.start();
            addSon(process);
            process.waitFor();
            removeSon(process);
        } catch (Exception e) {
            System.out.println("Error al ejecutar el proceso 'Son3': " + e.getMessage());
        }
    }

    //Ejercicio 4
    public static void createBackup() {
        Scanner scan = new Scanner(System.in);
        String fileDirectoryPath;
        System.out.print("Introduzca la ruta del archivo o directorio para el backup: ");
        fileDirectoryPath = scan.nextLine();
        File file = new File(fileDirectoryPath);

        if (!file.exists()) {
            System.err.println("Error: la ruta \"" + fileDirectoryPath + "\" no es correcta o no es un archivo o no es un directorio");
            return;
        }

        try {
            ProcessBuilder pb = new ProcessBuilder("java", "-jar", "out/artifacts/Son4_jar/Son4.jar", fileDirectoryPath);
            pb.inheritIO();
            Process process = pb.start();
            addSon(process);
            process.waitFor();
            removeSon(process);
        } catch (Exception e) {
            System.out.println("Error al ejecutar el proceso 'Son4': " + e.getMessage());
        }
    }

    //Ejercicio 5
    public static void compressFolder() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Introduzca la ruta de la carpeta o archivo que desea comprimir: ");
        String directoryPath = scan.nextLine();
        File directory = new File(directoryPath);

        if (!directory.exists()) {
            System.err.println("Error: no se ha encontrado la ruta " + directoryPath);
            return;
        }

        try {
            ProcessBuilder pb = new ProcessBuilder("java", "-jar", "out/artifacts/Son5_jar/Son5.jar", directoryPath);
            pb.inheritIO();
            Process process = pb.start();
            addSon(process);
            process.waitFor();
            removeSon(process);
        } catch (Exception e) {
            System.out.println("Error al ejecutar el proceso 'Son5': " + e.getMessage());

        }
    }

    //Ejercicio 6
    public static void monitorActiveProcesses() {
        Scanner scan = new Scanner(System.in);
        System.out.print("¿Desea ver algún proceso en concreto?(S/N): ");
        String option = scan.nextLine();
        while (!isValidateOption(option)) {
            System.out.println("Introduzca una respuesta válida. ¿Desea ver algún proceso en concreto?(S/N): ");
            option = scan.nextLine();
        }

        ProcessBuilder pb;

        if (option.equals("N") || option.equals("n")) {
            pb = new ProcessBuilder("java", "-jar", "out/artifacts/Son6_jar/Son6.jar");
        } else {
            System.out.print("Introduzca el proceso en específico que desea visualizar: ");
            String procesoElegido = scan.nextLine();
            pb = new ProcessBuilder("java", "-jar", "out/artifacts/Son6_jar/Son6.jar", procesoElegido);
        }

        try {
            pb.inheritIO();
            Process process = pb.start();
            addSon(process);
            process.waitFor();
            removeSon(process);
        } catch (Exception e) {
            System.err.println("Error al ejecutar el proceso hijo: " + e.getMessage());
        }
    }

    private static boolean isValidateOption(String option) {
        return option.equalsIgnoreCase("S") || option.equalsIgnoreCase("N");
    }

    //Ejercicio 7
    private static void addSon(Process p) {
        activeSons.add(p);
    }

    private static void removeSon(Process p) {
        activeSons.remove(p);
    }

    public static boolean hasActiveChildren() {
        for (Process p : activeSons) {
            if (p.isAlive()) {
                return true;
            }
        }
        return false;
    }
}


