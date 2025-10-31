import java.util.Arrays;
import java.util.Scanner;

/**
 * Programa: Ordenamiento y Búsqueda Binaria de Palabras
 * Descripción:
 * Permite al usuario llenar un arreglo estático de palabras (Strings) de tamaño
 * definido por él mismo. Una vez lleno el arreglo, el programa despliega un menú
 * que permite aplicar diferentes algoritmos de ordenamiento (Selección, Inserción,
 * Burbuja, Mezcla y Rápido) y realizar una búsqueda binaria sobre el arreglo ordenado.
 */
public class Ordenamiento_Busqueda {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("Permite al usuario llenar un arreglo estático");
        System.out.println("de palabras (Strings) de tamaño definido por él mismo.");
        System.out.println("==============================================\n");

        // 1️. Llenar el arreglo estático
        System.out.print("Ingrese el tamaño del arreglo: ");
        int n = Integer.parseInt(sc.nextLine());
        String[] palabras = new String[n];

        System.out.println("\nIngrese las " + n + " palabras:");
        for (int i = 0; i < n; i++) {
            System.out.print("Palabra [" + i + "]: ");
            palabras[i] = sc.nextLine().trim();
        }

        // Copia de respaldo para restaurar el arreglo
        String[] original = Arrays.copyOf(palabras, palabras.length);

        // 2️. Desplegar menú después de llenar el arreglo
        int opcion;
        do {
            System.out.println("""
                    
                    --- MENÚ PRINCIPAL ---
                    1. Ordenamiento por selección
                    2. Ordenamiento por inserción
                    3. Ordenamiento por burbuja
                    4. Ordenamiento por mezcla 
                    5. Ordenamiento rápido 
                    6. Restaurar arreglo original
                    7. Mostrar arreglo actual
                    8. Búsqueda binaria
                    9. Salir
                    """);

            System.out.print("Elija una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> { ordenamientoSeleccion(palabras);
                            mostrar("Selección", palabras); }
                case 2 -> { ordenamientoInsercion(palabras);
                            mostrar("Inserción", palabras); }
                case 3 -> { ordenamientoBurbuja(palabras);
                            mostrar("Burbuja", palabras); }
                case 4 -> { ordenamientoMezcla(palabras, 0, palabras.length - 1);
                            mostrar("Mezcla", palabras); }
                case 5 -> { ordenamientoRapido(palabras, 0, palabras.length - 1);
                            mostrar("Rápido", palabras); }
                case 6 -> { palabras = Arrays.copyOf(original, original.length);
                            System.out.println("Arreglo restaurado."); }
                case 7 -> System.out.println("Arreglo actual: " + Arrays.toString(palabras));
                case 8 -> {
                    if (!estaOrdenado(palabras)) {
                        System.out.println(" El arreglo no está ordenado. Ordene antes de buscar.");
                        break;
                    }
                    System.out.print("Palabra a buscar: ");
                    String objetivo = sc.nextLine().trim();
                    int pos = busquedaBinaria(palabras, objetivo);
                    if (pos >= 0)
                        System.out.println(" Palabra encontrada en posición " + pos + ": " + palabras[pos]);
                    else
                        System.out.println(" Palabra no encontrada.");
                }
                case 9 -> System.out.println("Saliendo del programa. Hasta luego!");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 9);
    }

    // -------------------------------------------------------------------------
    // SUBRUTINAS DE ORDENAMIENTO
    // -------------------------------------------------------------------------

    /** Ordenamiento por Selección — O(n^2) tiempo | O(1) espacio */
    public static void ordenamientoSeleccion(String[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int posMin = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j].compareToIgnoreCase(a[posMin]) < 0)
                    posMin = j;
            }
            if (posMin != i) {
                String temp = a[i];
                a[i] = a[posMin];
                a[posMin] = temp;
            }
        }
    }

    /** Ordenamiento por Inserción — O(n^2) promedio | O(n) mejor caso */
    public static void ordenamientoInsercion(String[] a) {
        for (int i = 1; i < a.length; i++) {
            String clave = a[i];
            int j = i - 1;
            while (j >= 0 && a[j].compareToIgnoreCase(clave) > 0) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = clave;
        }
    }

    /** Ordenamiento por Burbuja — O(n^2) tiempo | O(1) espacio */
    public static void ordenamientoBurbuja(String[] a) {
        boolean huboCambio;
        int n = a.length;
        do {
            huboCambio = false;
            for (int i = 0; i < n - 1; i++) {
                if (a[i].compareToIgnoreCase(a[i + 1]) > 0) {
                    String temp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = temp;
                    huboCambio = true;
                }
            }
            n--;
        } while (huboCambio);
    }

    /** Ordenamiento por Mezcla (Merge Sort) — O(n log n) tiempo | O(n) espacio */
    public static void ordenamientoMezcla(String[] a, int inicio, int fin) {
        if (inicio >= fin) return;
        int medio = (inicio + fin) / 2;
        ordenamientoMezcla(a, inicio, medio);
        ordenamientoMezcla(a, medio + 1, fin);
        mezclar(a, inicio, medio, fin);
    }

    private static void mezclar(String[] a, int inicio, int medio, int fin) {
        String[] aux = Arrays.copyOfRange(a, inicio, fin + 1);
        int i = 0, j = medio - inicio + 1, k = inicio;
        while (i <= medio - inicio && j <= fin - inicio) {
            if (aux[i].compareToIgnoreCase(aux[j]) <= 0) a[k++] = aux[i++];
            else a[k++] = aux[j++];
        }
        while (i <= medio - inicio) a[k++] = aux[i++];
        while (j <= fin - inicio) a[k++] = aux[j++];
    }

    /** Ordenamiento Rápido — O(n log n) promedio | O(n^2) peor caso */
    public static void ordenamientoRapido(String[] a, int inicio, int fin) {
        if (inicio >= fin) return;
        int p = particionar(a, inicio, fin);
        ordenamientoRapido(a, inicio, p - 1);
        ordenamientoRapido(a, p + 1, fin);
    }

    private static int particionar(String[] a, int inicio, int fin) {
        String pivote = a[fin];
        int i = inicio;
        for (int j = inicio; j < fin; j++) {
            if (a[j].compareToIgnoreCase(pivote) <= 0) {
                String temp = a[i]; a[i] = a[j]; a[j] = temp;
                i++;
            }
        }
        String temp = a[i]; a[i] = a[fin]; a[fin] = temp;
        return i;
    }

    // -------------------------------------------------------------------------
    // SUBRUTINA DE BÚSQUEDA BINARIA
    // -------------------------------------------------------------------------

    /** Búsqueda Binaria — O(log n) tiempo | O(1) espacio */
    public static int busquedaBinaria(String[] a, String objetivo) {
        int bajo = 0, alto = a.length - 1;
        while (bajo <= alto) {
            int medio = bajo + (alto - bajo) / 2;
            int cmp = a[medio].compareToIgnoreCase(objetivo);
            if (cmp == 0) return medio;
            if (cmp < 0) bajo = medio + 1;
            else alto = medio - 1;
        }
        return -1;
    }

    // -------------------------------------------------------------------------
    // SUBRUTINAS DE APOYO
    // -------------------------------------------------------------------------

    public static boolean estaOrdenado(String[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1].compareToIgnoreCase(a[i]) > 0) return false;
        }
        return true;
    }

    private static void mostrar(String metodo, String[] arreglo) {
        System.out.println("Ordenado por " + metodo + ": " + Arrays.toString(arreglo));
    }
}
