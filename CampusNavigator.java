import java.util.Scanner;

public class CampusNavigator {
    private static Scanner sc = new Scanner(System.in);
    private static Campus campus = new Campus();
    private static Estudiantes estudiantes = new Estudiantes();
    private static Incidencias incidencias = new Incidencias();
    private static Reportes reportes = new Reportes();

    public static void main(String[] args) {
        menuPrincipal();
    }

    private static void menuPrincipal() {
        while (true) {
            System.out.println("\n===== CAMPUS NAVIGATOR & ANALYTICS =====");
            System.out.println("1) Campus");
            System.out.println("2) Estudiantes");
            System.out.println("3) Incidencias");
            System.out.println("4) Reportes");
            System.out.println("5) Salir");
            System.out.print("Seleccione una opción: ");

            String opcion = sc.nextLine();
            switch (opcion) {
                case "1": campus.menuCampus(); break;
                case "2": estudiantes.menuEstudiantes(); break;
                case "3": incidencias.menuIncidencias(); break;
                case "4": reportes.menuReportes(); break;
                case "5": System.out.println("Saliendo..."); return;
                default: System.out.println("Opción inválida, intente de nuevo.");
            }
        }
    }
}
