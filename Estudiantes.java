import java.util.*;

public class Estudiantes {

    private AVLTree avl = new AVLTree();
    private Scanner sc = new Scanner(System.in);

    // Estrategias de ordenamiento
    private Map<String, Ordenamiento> estrategias;

    public Estudiantes() {
        estrategias = new HashMap<>();
        estrategias.put("Inserción", new InsertionSort());
        estrategias.put("Selección", new SelectionSort());
        estrategias.put("Shell", new ShellSort());
        estrategias.put("Quick", new QuickSort());
        estrategias.put("Merge", new MergeSort());
        estrategias.put("Heap", new HeapSort());
    }

    public void menuEstudiantes() {
        while (true) {
            System.out.println("\n--- MÓDULO ESTUDIANTES ---");
            System.out.println("1) Alta");
            System.out.println("2) Baja");
            System.out.println("3) Buscar");
            System.out.println("4) Ordenar");
            System.out.println("5) Listar");
            System.out.println("6) Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            String opcion = sc.nextLine();
            switch (opcion) {
                case "1": alta(); break;
                case "2": baja(); break;
                case "3": buscar(); break;
                case "4": ordenar(); break;
                case "5": listar(); break;
                case "6": return;
                default: System.out.println("Opción inválida.");
            }
        }
    }

    // ----------------- ALTA -----------------
    private void alta() {
        System.out.print("ID del estudiante: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Carrera: ");
        String carrera = sc.nextLine();
        System.out.print("Promedio: ");
        double promedio = Double.parseDouble(sc.nextLine());

        Estudiante est = new Estudiante(id, nombre, carrera, promedio);
        avl.insert(est);
        System.out.println("Estudiante agregado correctamente.");
    }

    // ----------------- BAJA -----------------
    private void baja() {
        System.out.print("Ingrese ID del estudiante a eliminar: ");
        int id = Integer.parseInt(sc.nextLine());
        avl.delete(id);
        System.out.println("Operación de eliminación realizada.");
    }

    // ----------------- BUSCAR -----------------
    private void buscar() {
        System.out.println("1) Buscar por ID");
        System.out.println("2) Buscar por nombre");
        System.out.print("Opción: ");
        String op = sc.nextLine();
        if (op.equals("1")) {
            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());
            Estudiante est = avl.searchById(id);
            if (est != null) System.out.println(est);
            else System.out.println("No encontrado.");
        } else if (op.equals("2")) {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            List<Estudiante> resultados = avl.searchByName(nombre);
            if (resultados.isEmpty()) System.out.println("No encontrado.");
            else for (Estudiante e : resultados) System.out.println(e);
        } else System.out.println("Opción inválida.");
    }

    // ----------------- LISTAR -----------------
    private void listar() {
        List<Estudiante> lista = avl.toList();
        System.out.println("Listado de estudiantes:");
        for (Estudiante e : lista) System.out.println(e);
    }

    // ----------------- ORDENAR -----------------
    private void ordenar() {
        System.out.println("Seleccione algoritmo: ");
        int i = 1;
        List<String> keys = new ArrayList<>(estrategias.keySet());
        for (String key : keys) System.out.println(i++ + ") " + key);
        System.out.print("Opción: ");
        int op = Integer.parseInt(sc.nextLine());
        if (op < 1 || op > keys.size()) { System.out.println("Opción inválida"); return; }

        String nombreAlg = keys.get(op - 1);
        Ordenamiento algoritmo = estrategias.get(nombreAlg);
        List<Estudiante> lista = avl.toList();
        algoritmo.sort(lista);

        System.out.println("Lista ordenada por " + nombreAlg + ":");
        for (Estudiante e : lista) System.out.println(e);
    }

    // =================== CLASE ESTUDIANTE ===================
    public static class Estudiante {
        int id;
        String nombre;
        String carrera;
        double promedio;

        public Estudiante(int id, String nombre, String carrera, double promedio) {
            this.id = id;
            this.nombre = nombre;
            this.carrera = carrera;
            this.promedio = promedio;
        }

        @Override
        public String toString() {
            return "ID: " + id + ", Nombre: " + nombre + ", Carrera: " + carrera + ", Promedio: " + promedio;
        }
    }

    // =================== AVL TREE ===================
    class AVLTree {
        class Node {
            Estudiante est;
            Node left, right;
            int height;
            Node(Estudiante est) { this.est = est; height = 1; }
        }

        private Node root;

        // Insertar
        public void insert(Estudiante e) { root = insertRec(root, e); }

        private Node insertRec(Node node, Estudiante e) {
            if (node == null) return new Node(e);
            if (e.id < node.est.id) node.left = insertRec(node.left, e);
            else if (e.id > node.est.id) node.right = insertRec(node.right, e);
            else { System.out.println("ID duplicado."); return node; }

            node.height = 1 + Math.max(height(node.left), height(node.right));
            return balance(node);
        }

        // Eliminar
        public void delete(int id) { root = deleteRec(root, id); }

        private Node deleteRec(Node node, int id) {
            if (node == null) return null;
            if (id < node.est.id) node.left = deleteRec(node.left, id);
            else if (id > node.est.id) node.right = deleteRec(node.right, id);
            else {
                if (node.left == null) return node.right;
                if (node.right == null) return node.left;
                Node min = minValueNode(node.right);
                node.est = min.est;
                node.right = deleteRec(node.right, min.est.id);
            }
            node.height = 1 + Math.max(height(node.left), height(node.right));
            return balance(node);
        }

        private Node minValueNode(Node node) { while (node.left != null) node = node.left; return node; }

        // Buscar por ID
        public Estudiante searchById(int id) { return searchRec(root, id); }
        private Estudiante searchRec(Node node, int id) {
            if (node == null) return null;
            if (id == node.est.id) return node.est;
            if (id < node.est.id) return searchRec(node.left, id);
            else return searchRec(node.right, id);
        }

        // Buscar por nombre
        public List<Estudiante> searchByName(String nombre) {
            List<Estudiante> res = new ArrayList<>();
            searchNameRec(root, nombre, res);
            return res;
        }

        private void searchNameRec(Node node, String nombre, List<Estudiante> res) {
            if (node == null) return;
            if (node.est.nombre.equalsIgnoreCase(nombre)) res.add(node.est);
            searchNameRec(node.left, nombre, res);
            searchNameRec(node.right, nombre, res);
        }

        // Convertir a lista (in-order)
        public List<Estudiante> toList() {
            List<Estudiante> lista = new ArrayList<>();
            inOrder(root, lista);
            return lista;
        }

        private void inOrder(Node node, List<Estudiante> lista) {
            if (node == null) return;
            inOrder(node.left, lista);
            lista.add(node.est);
            inOrder(node.right, lista);
        }

        // AVL balance
        private int height(Node node) { return node == null ? 0 : node.height; }
        private int getBalance(Node node) { return node == null ? 0 : height(node.left) - height(node.right); }

        private Node balance(Node node) {
            int balance = getBalance(node);
            if (balance > 1) {
                if (getBalance(node.left) < 0) node.left = rotateLeft(node.left);
                return rotateRight(node);
            }
            if (balance < -1) {
                if (getBalance(node.right) > 0) node.right = rotateRight(node.right);
                return rotateLeft(node);
            }
            return node;
        }

        private Node rotateRight(Node y) {
            Node x = y.left;
            Node T2 = x.right;
            x.right = y; y.left = T2;
            y.height = Math.max(height(y.left), height(y.right)) + 1;
            x.height = Math.max(height(x.left), height(x.right)) + 1;
            return x;
        }

        private Node rotateLeft(Node x) {
            Node y = x.right;
            Node T2 = y.left;
            y.left = x; x.right = T2;
            x.height = Math.max(height(x.left), height(x.right)) + 1;
            y.height = Math.max(height(y.left), height(y.right)) + 1;
            return y;
        }
    }

    // =================== ESTRATEGIAS DE ORDENAMIENTO ===================
    interface Ordenamiento { void sort(List<Estudiante> lista); }

    class InsertionSort implements Ordenamiento {
        public void sort(List<Estudiante> lista) {
            for (int i = 1; i < lista.size(); i++) {
                Estudiante key = lista.get(i);
                int j = i - 1;
                while (j >= 0 && lista.get(j).id > key.id) {
                    lista.set(j + 1, lista.get(j));
                    j--;
                }
                lista.set(j + 1, key);
            }
        }
    }

    class SelectionSort implements Ordenamiento {
        public void sort(List<Estudiante> lista) {
            for (int i = 0; i < lista.size() - 1; i++) {
                int min = i;
                for (int j = i + 1; j < lista.size(); j++)
                    if (lista.get(j).id < lista.get(min).id) min = j;
                Collections.swap(lista, i, min);
            }
        }
    }

    class ShellSort implements Ordenamiento {
        public void sort(List<Estudiante> lista) {
            int n = lista.size();
            for (int gap = n/2; gap > 0; gap /= 2) {
                for (int i = gap; i < n; i++) {
                    Estudiante temp = lista.get(i);
                    int j;
                    for (j = i; j >= gap && lista.get(j - gap).id > temp.id; j -= gap)
                        lista.set(j, lista.get(j - gap));
                    lista.set(j, temp);
                }
            }
        }
    }

    class QuickSort implements Ordenamiento {
        public void sort(List<Estudiante> lista) { quickSort(lista, 0, lista.size() - 1); }
        private void quickSort(List<Estudiante> l, int low, int high) {
            if (low < high) {
                int pi = partition(l, low, high);
                quickSort(l, low, pi - 1);
                quickSort(l, pi + 1, high);
            }
        }
        private int partition(List<Estudiante> l, int low, int high) {
            Estudiante pivot = l.get(high);
            int i = low - 1;
            for (int j = low; j < high; j++) {
                if (l.get(j).id <= pivot.id) {
                    i++;
                    Collections.swap(l, i, j);
                }
            }
            Collections.swap(l, i + 1, high);
            return i + 1;
        }
    }

    class MergeSort implements Ordenamiento {
        public void sort(List<Estudiante> lista) { mergeSort(lista, 0, lista.size() - 1); }
        private void mergeSort(List<Estudiante> l, int left, int right) {
            if (left < right) {
                int mid = (left + right) / 2;
                mergeSort(l, left, mid);
                mergeSort(l, mid + 1, right);
                merge(l, left, mid, right);
            }
        }
        private void merge(List<Estudiante> l, int left, int mid, int right) {
            List<Estudiante> temp = new ArrayList<>();
            int i = left, j = mid + 1;
            while (i <= mid && j <= right) {
                if (l.get(i).id <= l.get(j).id) temp.add(l.get(i++));
                else temp.add(l.get(j++));
            }
            while (i <= mid) temp.add(l.get(i++));
            while (j <= right) temp.add(l.get(j++));
            for (int k = 0; k < temp.size(); k++) l.set(left + k, temp.get(k));
        }
    }

    class HeapSort implements Ordenamiento {
        public void sort(List<Estudiante> lista) {
            PriorityQueue<Estudiante> heap = new PriorityQueue<>(Comparator.comparingInt(e -> e.id));
            heap.addAll(lista);
            lista.clear();
            while (!heap.isEmpty()) lista.add(heap.poll());
        }
    }
}
