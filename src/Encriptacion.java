import java.util.Scanner;

public class Encriptacion {
    Scanner sc = new Scanner(System.in);

    public void encriptar() {
        try {
            System.out.println("");
            System.out.print("Ingrese el texto a encriptar: ");
            String texto = sc.nextLine();
            char array[] = texto.toCharArray();
            for (int i = 0; i < array.length; i++) {
                array[i] = (char) (array[i] + (char)5);
            }

            String encriptado = String.valueOf(array);
            System.out.println("");
            System.out.println("Texto encriptado: " + encriptado);
        } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
        }
    }

    public void desencriptar() {
        try {
            System.out.println("");
            System.out.print("Ingrese el texto a desencriptar: ");
            String texto = sc.nextLine();
            char array[] = texto.toCharArray();
            for (int i = 0; i < array.length; i++) {
                array[i] = (char) (array[i] - (char)5);
            }

            String desencriptado = String.valueOf(array);
            System.out.println("");
            System.out.println("Texto desencriptado: " + desencriptado);
        } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
        }
    }

    public void menu () {

        boolean finalizar = false;

        while (!finalizar) {
            System.out.println("\nMenu");
            System.out.println("1. Encriptar");
            System.out.println("2. Desencriptar");
            System.out.println("3. Salir");
            System.out.print("Ingrese una opcion: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    encriptar();
                    break;
                case 2:
                    desencriptar();
                    break;
                case 3:
                    finalizar = true;
                    System.out.println("");
                    System.out.println("Finalizando...");
                    System.out.println("");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        }
    }
}
