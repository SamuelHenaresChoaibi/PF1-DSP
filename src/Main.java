import auxiliar.MainOptions;

void main() throws Exception {
    Scanner scan = new Scanner(System.in);
    int option;
    MainOptions mainOptions = new MainOptions();

    while(true) {
        mainOptions.showOptionsMenu();
        System.out.print("\nOpción: ");
        option = scan.nextInt();

        while(!mainOptions.validOption(option)){
            System.out.print("Introduce una opción válida: ");
            option = scan.nextInt();
        }

        mainOptions.setOption(option);
        mainOptions.chooseAnOption();
        mainOptions.resetOption();
    }
}
