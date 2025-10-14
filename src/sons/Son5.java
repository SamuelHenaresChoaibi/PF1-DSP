package sons;

import java.io.File;
import java.io.IOException;

public class Son5 {
    static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Error: falta la ruta del directorio o fichero");
            return;
        }

        String directoryFilePath = args[0];
        File directoryFile = new File(directoryFilePath);

        if (!directoryFile.exists()) {
            System.err.println("Error: el archivo o directorio no existe.");
            return;
        }

        File compressedDirectories = new File("compressed");
        if (!compressedDirectories.exists()) {
            compressedDirectories.mkdirs();
        }

        String baseName;
        if (directoryFile.isFile()) {
            String fileName = directoryFile.getName();
            int dotIndex = fileName.lastIndexOf('.');
            baseName = (dotIndex != -1) ? fileName.substring(0, dotIndex) : fileName;
        } else {
            baseName = directoryFile.getName();
        }

        String absolutePathTar = compressedDirectories.getAbsolutePath() + File.separator + baseName + ".tar";
        String command = "cmd /c tar -cf \"" + absolutePathTar + "\" \"" + directoryFile.getAbsolutePath() + "\"";

        try {
            Process process = Runtime.getRuntime().exec(command);
            int exitCode = process.waitFor();

            if (exitCode == 0) {
                System.out.println("Archivo comprimido creado correctamente: " + absolutePathTar);
            } else {
                System.err.println("Error al ejecutar tar. Código de salida: " + exitCode);
            }
        } catch (IOException | InterruptedException e) {
            System.err.println("Error al comprimir el archivo o carpeta: " + e.getMessage());
        }
    }
}