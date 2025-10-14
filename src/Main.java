import auxiliar.MainOptions;

void main() throws Exception {
    Scanner scan = new Scanner(System.in);
    int option;
    MainOptions mainOptions = new MainOptions();

    while (true) {
        mainOptions.showOptionsMenu();
        System.out.print("\nOpción: ");

        try {
            option = scan.nextInt();
            while (!mainOptions.validOption(option)) {
                System.out.print("Introduce una opción válida: ");
                option = scan.nextInt();
            }
            mainOptions.setOption(option);
            mainOptions.chooseAnOption();
            mainOptions.resetOption();
        } catch (InputMismatchException e) {
            System.err.println("Error: debe introducir un número válido.");
            scan.nextLine();
        } catch (Exception e) {
            System.err.println("Error al ejecutar la opción: " + e.getMessage());
        }
    }
}
