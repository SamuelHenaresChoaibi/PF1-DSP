package auxiliar;

import father.Father;

public class MainOptions {
    private int option;

    public MainOptions(){}

    public int getOption() {
        return option;
    }

    public void setOption(int option) {
        this.option = option;
    }

    public void resetOption(){
        option = 0;
    }

    public void showOptionsMenu(){
        System.out.println("\n-------------------------");
        System.out.println("-----------MENÚ----------");
        System.out.println("-------------------------");
        System.out.println("""
                
                1. Mostrar información del sistema\
                
                2. Listar archivos en un directiorio\
                
                3. Buscar dentro de un fichero\
                
                4. Crear una copia de seguridad (backup)\
                
                5. Comprimir un fichero o carpeta\
                
                6. Monitorizar procesos activos\
                
                7. Salir del programa""");
    }

    public boolean validOption(int option){
        return option <= 7 && option >= 1;
    }

    public void chooseAnOption() throws Exception {
        switch(option){
            case 1:
                Father.showSystemInfo();
                break;
            case 2:
                Father.listFilesDirectory();
                break;
            case 3:
                Father.searchInFile();
                break;
            case 4:
                Father.createBackup();
                break;
            case 5:
                Father.compressFolder();
                break;
            case 6:
                Father.monitorActiveProcesses();
                break;
            case 7:
                if(Father.hasActiveChildren()){
                    System.out.println("No puede salir: aún hay procesos hijos en ejecución.");
                }else{
                    System.out.println("¡Ha salido del programa con éxito!");
                    System.exit(0);
                }
                break;
            default:
                throw new Exception("Opción no válida");
        }
    }

}
