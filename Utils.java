import java.util.Scanner;

public class Utils {
    private static Scanner sc = new Scanner(System.in);

    public static int leerEntero(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Número inválido, intente de nuevo.");
            }
        }
    }
}
