import java.util.Scanner;
public class ManipulacionTexto {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa un texto: ");
        String texto = entrada.nextLine();
        String palabras[] = texto.split(" ");
        int contador = 0;
        for (int i = 0; i < palabras.length; i++) {
            if (palabras[i].equalsIgnoreCase("ingenieria")) {
                contador++;
            }
        }
        System.out.println("La palabra 'ingenieria' aparece " + contador + " veces.");
        entrada.close();
    }
}
