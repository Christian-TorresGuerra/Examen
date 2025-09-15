public class Incidencia {
    public int id;
    public String titulo;
    public int prioridad;
    public long timestamp;

    public Incidencia(int id, String titulo, int prioridad) {
        this.id = id;
        this.titulo = titulo;
        this.prioridad = prioridad;
        this.timestamp = System.currentTimeMillis();
    }

    public String toString() {
        return id + " - " + titulo + " - " + prioridad + " - " + timestamp;
    }
}
