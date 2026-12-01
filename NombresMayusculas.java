import java.util.Scanner;
public class NombresMayusculas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa tu nombre completo: ");
        String nombre = entrada.nextLine();
        String nombreMayusculas = nombre.toUpperCase();
        System.out.println("Nombre en mayúsculas: " + nombreMayusculas);
        entrada.close();
    }
}
