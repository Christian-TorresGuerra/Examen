import java.util.*;

public class Campus {
    private Map<String, List<Arista>> grafo = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    // Clase interna Arista
    static class Arista {
        String destino;
        int peso;
        Arista(String destino, int peso) { this.destino = destino; this.peso = peso; }
    }

    // MENÚ CAMPUS
    public void menuCampus() {
        while (true) {
            System.out.println("\n--- MÓDULO CAMPUS ---");
            System.out.println("1) Cargar grafo");
            System.out.println("2) BFS");
            System.out.println("3) DFS");
            System.out.println("4) Dijkstra");
            System.out.println("5) Árbol de expansión mínima (Prim)");
            System.out.println("6) Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            String opcion = sc.nextLine();
            switch (opcion) {
                case "1": cargarGrafo(); break;
                case "2": bfs(); break;
                case "3": dfs(); break;
                case "4": dijkstra(); break;
                case "5": mstPrim(); break;
                case "6": return;
                default: System.out.println("Opción inválida.");
            }
        }
    }

    // CARGAR GRAFO
    private void cargarGrafo() {
        int n = leerEntero("Ingrese número de nodos: ");
        grafo.clear();
        for (int i = 0; i < n; i++) {
            System.out.print("Nombre del edificio " + (i + 1) + ": ");
            String edificio = sc.nextLine();
            grafo.put(edificio, new ArrayList<>());
        }

        System.out.println("Ingrese aristas en formato: origen->destino peso (ej: A->B 5). Escriba 'fin' para terminar:");
        while (true) {
            String linea = sc.nextLine();
            if (linea.equalsIgnoreCase("fin")) break;

            String[] partes = linea.split(" ");
            if (partes.length != 2) { System.out.println("Formato incorrecto."); continue; }

            String[] nodos = partes[0].split("->");
            if (nodos.length != 2) { System.out.println("Formato de nodos incorrecto."); continue; }

            String origen = nodos[0], destino = nodos[1];
            int peso;
            try { peso = Integer.parseInt(partes[1]); } 
            catch (NumberFormatException e) { System.out.println("Peso inválido."); continue; }

            if (!grafo.containsKey(origen) || !grafo.containsKey(destino)) {
                System.out.println("Nodo no existe."); continue;
            }

            grafo.get(origen).add(new Arista(destino, peso));
            grafo.get(destino).add(new Arista(origen, peso));
        }
        System.out.println("Grafo cargado correctamente.");
    }

    // MÉTODO AUXILIAR PARA LEER ENTEROS
    private int leerEntero(String mensaje) {
        int valor;
        while (true) {
            System.out.print(mensaje);
            try { valor = Integer.parseInt(sc.nextLine()); break; }
            catch (NumberFormatException e) { System.out.println("Debe ingresar un número válido."); }
        }
        return valor;
    }

    // BFS
    private void bfs() {
        System.out.print("Nodo inicial: ");
        String start = sc.nextLine();
        if (!grafo.containsKey(start)) { System.out.println("Nodo no existe."); return; }

        Set<String> visitado = new HashSet<>();
        Queue<String> q = new LinkedList<>();
        q.add(start);
        visitado.add(start);
        System.out.print("BFS: ");
        while (!q.isEmpty()) {
            String u = q.poll();
            System.out.print(u + " ");
            for (Arista a : grafo.get(u)) {
                if (!visitado.contains(a.destino)) {
                    visitado.add(a.destino);
                    q.add(a.destino);
                }
            }
        }
        System.out.println();
    }

    // DFS
    private void dfs() {
        System.out.print("Nodo inicial: ");
        String start = sc.nextLine();
        if (!grafo.containsKey(start)) { System.out.println("Nodo no existe."); return; }
        Set<String> visitado = new HashSet<>();
        System.out.print("DFS: ");
        dfsRec(start, visitado);
        System.out.println();
    }

    private void dfsRec(String u, Set<String> visitado) {
        visitado.add(u);
        System.out.print(u + " ");
        for (Arista a : grafo.get(u)) {
            if (!visitado.contains(a.destino)) dfsRec(a.destino, visitado);
        }
    }

    // DIJKSTRA
    private void dijkstra() {
        System.out.print("Nodo inicio: ");
        String start = sc.nextLine();
        System.out.print("Nodo destino: ");
        String end = sc.nextLine();
        if (!grafo.containsKey(start) || !grafo.containsKey(end)) { System.out.println("Nodo no existe."); return; }

        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> prev = new HashMap<>();
        for (String v : grafo.keySet()) dist.put(v, Integer.MAX_VALUE);
        dist.put(start, 0);

        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));
        pq.add(start);

        while (!pq.isEmpty()) {
            String u = pq.poll();
            for (Arista a : grafo.get(u)) {
                int alt = dist.get(u) + a.peso;
                if (alt < dist.get(a.destino)) {
                    dist.put(a.destino, alt);
                    prev.put(a.destino, u);
                    pq.add(a.destino);
                }
            }
        }

        if (dist.get(end) == Integer.MAX_VALUE) {
            System.out.println("No hay ruta disponible.");
            return;
        }

        List<String> path = new ArrayList<>();
        for (String at = end; at != null; at = prev.get(at)) path.add(at);
        Collections.reverse(path);
        System.out.println("Ruta más corta: " + path);
        System.out.println("Costo total: " + dist.get(end));
    }

    // MST PRIM
    private void mstPrim() {
        if (grafo.isEmpty()) { System.out.println("Grafo vacío."); return; }
        String start = grafo.keySet().iterator().next();
        Set<String> visitado = new HashSet<>();
        PriorityQueue<Arista> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.peso));
        pq.addAll(grafo.get(start));
        visitado.add(start);
        int costoTotal = 0;
        List<String> aristasSeleccionadas = new ArrayList<>();

        while (!pq.isEmpty() && visitado.size() < grafo.size()) {
            Arista a = pq.poll();
            if (!visitado.contains(a.destino)) {
                visitado.add(a.destino);
                costoTotal += a.peso;
                aristasSeleccionadas.add(a.destino + " (" + a.peso + ")");
                pq.addAll(grafo.get(a.destino));
            }
        }

        if (visitado.size() != grafo.size()) System.out.println("Grafo disconexo, MST no puede completarse.");
        else System.out.println("MST aristas: " + aristasSeleccionadas + ", Costo total: " + costoTotal);
    }
}
