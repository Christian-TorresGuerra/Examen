public class Estudiante {
    public int id;
    public String nombre;
    public String carrera;
    public double promedio;

    public Estudiante(int id, String nombre, String carrera, double promedio) {
        this.id = id;
        this.nombre = nombre;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    public String toString() {
        return id + " - " + nombre + " - " + carrera + " - " + promedio;
    }
}
