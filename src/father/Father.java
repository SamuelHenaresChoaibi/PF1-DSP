package father;

public class Father {
    public static void showSystemInfo() {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "java", "-jar", "out/artifacts/PF1_DSP_jar/PF1-DSP.jar", "PF1-DSP.sons.Son1"
            );
            pb.inheritIO();
            Process process = pb.start();
            process.waitFor();
        } catch (Exception e) {
            System.out.println("Error al ejecutar el proceso Son1: " + e.getMessage());
        }
    }
}
