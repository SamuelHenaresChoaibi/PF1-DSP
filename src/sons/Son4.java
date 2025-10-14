package sons;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Son4 {
    static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Error: falta la ruta del archivo / directorio");
            return;
        }

        String fileDirectoryPath = args[0];
        File original = new File(fileDirectoryPath);

        if (!original.exists()) {
            System.err.println("Error: la ruta \"" + fileDirectoryPath + "\" no es correcta o no es un archivo o no es un directorio");
            return;
        }

        File backupDirectory = new File("backup");
        if (!backupDirectory.exists()) {
            backupDirectory.mkdirs();
        }

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm");
        String dateTime = LocalDateTime.now().format(dateTimeFormatter);

        try {
            if (original.isFile()) {
                String fileName = original.getName();
                String backupFileName = fileName.substring(0, fileName.lastIndexOf('.')) + "_" + dateTime + fileName.substring(fileName.lastIndexOf('.'));
                File backupFile = new File(backupDirectory, backupFileName);
                Files.copy(original.toPath(), backupFile.toPath());
                System.out.println("Copia de seguridad creada: " + backupFile.getAbsolutePath());
            } else {
                String backupDirName = original.getName() + "_" + dateTime;
                String backupPath = new File(backupDirectory, backupDirName).getPath();
                copyDirectories(original.getPath(), backupPath);
                System.out.println("Copia de seguridad creada: " + backupPath);
            }
        } catch (IOException e) {
            System.err.println("Error al crear la copia de seguridad: " + e.getMessage());
        }

    }

    private static void copyDirectories(String originalDirectoryPath, String backupPath) throws IOException {
        File originalDir = new File(originalDirectoryPath);
        File backupDir = new File(backupPath);

        if (!backupDir.exists()) {
            backupDir.mkdirs();
        }

        File[] files = originalDir.listFiles();
        if (files == null) {
            System.err.println("No se pudo listar el contenido del directorio: " + originalDirectoryPath);
            return;
        }

        for (File file : files) {
            File backupFile = new File(backupDir, file.getName());
            if (file.isFile()) {
                Files.copy(file.toPath(), backupFile.toPath());
            } else if (file.isDirectory()) {
                copyDirectories(file.getPath(), backupFile.getPath());
            }
        }
    }
}
