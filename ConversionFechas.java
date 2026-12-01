import java.time.LocalDate;
import java.util.Scanner;
public class ConversionFechas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa una fecha (YYYY-MM-DD): ");
        String fechaTexto = entrada.nextLine();
        LocalDate fecha = LocalDate.parse(fechaTexto);
        LocalDate unaSemanaDespues = fecha.plusWeeks(1);
        LocalDate unmesAntes = fecha.minusMonths(1);
        System.out.println("Una semana después de " + unaSemanaDespues);
        System.out.println("Un mes antes: " + unmesAntes);
        entrada.close();
    }
}
