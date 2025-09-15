import java.util.Scanner;

public class Reportes {
    private Scanner sc = new Scanner(System.in);

    public void menuReportes() {
        while (true) {
            System.out.println("\n--- MÓDULO REPORTES ---");
            System.out.println("1) Tiempos de ordenamiento (Estudiantes)");
            System.out.println("2) Métricas de rutas (Campus)");
            System.out.println("3) Tamaños de estructuras");
            System.out.println("4) Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            String opcion = sc.nextLine();
            switch (opcion) {
                case "1": System.out.println("Funcionalidad en desarrollo..."); break;
                case "2": System.out.println("Funcionalidad en desarrollo..."); break;
                case "3": System.out.println("Funcionalidad en desarrollo..."); break;
                case "4": return;
                default: System.out.println("Opción inválida.");
            }
        }
    }
}
