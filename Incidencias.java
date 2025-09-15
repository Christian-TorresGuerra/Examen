import java.util.*;

public class Incidencias {

    // ----------------- Clase Incidencia -----------------
    static class Incidencia {
        int id;
        String titulo;
        int prioridad; // 1 = alta, 2 = media, 3 = baja
        long timestamp;

        Incidencia(int id, String titulo, int prioridad) {
            this.id = id;
            this.titulo = titulo;
            this.prioridad = prioridad;
            this.timestamp = System.currentTimeMillis();
        }

        @Override
        public String toString() {
            return String.format("ID: %d, Titulo: %s, Prioridad: %d, Timestamp: %d",
                    id, titulo, prioridad, timestamp);
        }
    }

    // ----------------- MinHeap -----------------
    static class MinHeap {
        private List<Incidencia> heap = new ArrayList<>();

        private int parent(int i) { return (i-1)/2; }
        private int left(int i) { return 2*i+1; }
        private int right(int i) { return 2*i+2; }

        private void swap(int i, int j) {
            Incidencia temp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, temp);
        }

        public void insert(Incidencia inc) {
            heap.add(inc);
            int i = heap.size() - 1;
            while (i != 0 && compare(heap.get(parent(i)), heap.get(i)) > 0) {
                swap(i, parent(i));
                i = parent(i);
            }
        }

        public Incidencia extractMin() {
            if (heap.isEmpty()) return null;
            if (heap.size() == 1) return heap.remove(0);
            Incidencia root = heap.get(0);
            heap.set(0, heap.remove(heap.size()-1));
            minHeapify(0);
            return root;
        }

        private void minHeapify(int i) {
            int l = left(i), r = right(i);
            int smallest = i;
            if (l < heap.size() && compare(heap.get(l), heap.get(smallest)) < 0) smallest = l;
            if (r < heap.size() && compare(heap.get(r), heap.get(smallest)) < 0) smallest = r;
            if (smallest != i) {
                swap(i, smallest);
                minHeapify(smallest);
            }
        }

        // Comparar por prioridad y timestamp
        private int compare(Incidencia a, Incidencia b) {
            if (a.prioridad != b.prioridad) return Integer.compare(a.prioridad, b.prioridad);
            return Long.compare(a.timestamp, b.timestamp);
        }

        public void cambiarPrioridad(int id, int nuevaPrioridad) {
            for (int i = 0; i < heap.size(); i++) {
                if (heap.get(i).id == id) {
                    heap.get(i).prioridad = nuevaPrioridad;
                    buildHeap();
                    return;
                }
            }
            System.out.println("Incidencia no encontrada.");
        }

        private void buildHeap() {
            for (int i = heap.size()/2-1; i>=0; i--) minHeapify(i);
        }

        public void listar() {
            if (heap.isEmpty()) { System.out.println("Heap vacío."); return; }
            heap.forEach(System.out::println);
        }
    }

    private MinHeap heap = new MinHeap();
    private Scanner sc = new Scanner(System.in);
    private int nextId = 1;

    // ----------------- Menú -----------------
    public void menuIncidencias() {
        while (true) {
            System.out.println("\n--- MÓDULO INCIDENCIAS ---");
            System.out.println("1) Insertar incidencia");
            System.out.println("2) Cambiar prioridad");
            System.out.println("3) Atender siguiente");
            System.out.println("4) Listar incidencias");
            System.out.println("5) Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            String opcion = sc.nextLine();
            switch(opcion) {
                case "1": insertar(); break;
                case "2": cambiarPrioridad(); break;
                case "3": atenderSiguiente(); break;
                case "4": listar(); break;
                case "5": return;
                default: System.out.println("Opción inválida.");
            }
        }
    }

    private void insertar() {
        System.out.print("Titulo: "); String titulo = sc.nextLine();
        System.out.print("Prioridad (1=alta,2=media,3=baja): "); int prio = Integer.parseInt(sc.nextLine());
        heap.insert(new Incidencia(nextId++, titulo, prio));
        System.out.println("Incidencia insertada.");
    }

    private void cambiarPrioridad() {
        System.out.print("ID de incidencia: "); int id = Integer.parseInt(sc.nextLine());
        System.out.print("Nueva prioridad (1=alta,2=media,3=baja): "); int prio = Integer.parseInt(sc.nextLine());
        heap.cambiarPrioridad(id, prio);
        System.out.println("Prioridad actualizada.");
    }

    private void atenderSiguiente() {
        Incidencia inc = heap.extractMin();
        if (inc == null) System.out.println("No hay incidencias.");
        else System.out.println("Atendiendo: " + inc);
    }

    private void listar() { heap.listar(); }
}


