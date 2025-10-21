
/**Clase que implementa algoritmos de Ordenamiento */
public class OrdenamientosNoCuadraticos {

 /**
     * Implementación del algoritmo Counting Sort.
     * Ordena un arreglo de enteros de forma ascendente.
     * 
     * @param arreglo el arreglo de Integer a ordenar
     */
    public static void countingSort(Integer[] arreglo) {
        int max = obtenerMax(arreglo);
        int[] conteo = new int[max + 1];

        // Contar ocurrencias de cada elemento
        for (int i = 0; i < arreglo.length; i++) {
            conteo[arreglo[i]]++;
        }

        // Reconstruir el arreglo ordenado
        int indice = 0;
        for (int j = 0; j < conteo.length; j++) {
            while (conteo[j] > 0) {
                arreglo[indice] = j;
                indice++;
                conteo[j]--;
            }
        }
    }

/**
 * Obtiene el elemento mayor en un arreglo de enteros.
 * 
 * @param arreglo el arreglo de Integer
 * @return el elemento mayor del arreglo
 */
private static int obtenerMax(Integer[] arreglo) {
    int max = arreglo[0];
    for (int i = 1; i < arreglo.length; i++) {
        if (arreglo[i] > max) {
            max = arreglo[i];
        }
    }
    return max;
}


    /**
 * Recibe una lista de genericos y la ordena usando MergeSort.
 *
 * @param lista lista a ordenar
 */
public static <T extends Comparable<T>> void mergeSort(ListaDoblementeLigada<T> lista) {
    if (lista.longitud < 2) return;

    ListaDoblementeLigada<T> izquierda = new ListaDoblementeLigada<>();
    ListaDoblementeLigada<T> derecha = new ListaDoblementeLigada<>();

    int mitad = lista.longitud / 2;
    int i = 0;

    // Usando for-each
    for (T aux : lista) {
        if (i < mitad) {
            izquierda.insertar(aux);
        } else {
            derecha.insertar(aux);
        }
        i++;
    }

    mergeSort(izquierda);
    mergeSort(derecha);

    ListaDoblementeLigada<T> ordenada = mezclar(izquierda, derecha);

    lista.cabeza = ordenada.cabeza;
    lista.rabo = ordenada.rabo;
    lista.longitud = ordenada.longitud;
}

  /**
 * Mezcla dos listas doblemente ligadas ordenadas y devuelve una nueva lista
 * ordenada.
 * 
 * @param li  lista izquierda ordenada
 * @param ld  lista derecha ordenada
 * @return una nueva lista doblemente ligada ordenada con los elementos de ambas listas
 */
public static <T extends Comparable<T>> ListaDoblementeLigada<T> mezclar(ListaDoblementeLigada<T> li,ListaDoblementeLigada<T> ld) {

    ListaDoblementeLigada<T> resultado = new ListaDoblementeLigada<>();

    ListaDoblementeLigada<T>.Nodo ni = li.cabeza;
    ListaDoblementeLigada<T>.Nodo nd = ld.cabeza;

    while (ni != null && nd != null) {
        if (ni.elemento.compareTo(nd.elemento) <= 0) {
            resultado.insertar(ni.elemento);
            ni = ni.siguiente;
        } else {
            resultado.insertar(nd.elemento);
            nd = nd.siguiente;
        }
    }

    ListaDoblementeLigada<T>.Nodo restante = (ni != null) ? ni : nd;
    while (restante != null) {
        resultado.insertar(restante.elemento);
        restante = restante.siguiente;
    }

    return resultado;
}

/**
 * Ordena el arreglo completo usando quickSortAux.
 *
 * @param arreglo arreglo de elementos comparables
 */
public static <T extends Comparable<T>> void quickSort(T[] arreglo) {
    quickSortAux(arreglo, 0, arreglo.length - 1);

}

/**

 * Recibe un arreglo generico, y dos ındices inicio y final y ordena el subarreglo delimitado por
estos ındices.
 *
 * @param arreglo arreglo de elementos comparables
 * @param inicio índice inicial
 * @param fin índice final
 */
public static <T extends Comparable<T>> void quickSortAux(T[] arreglo, int inicio, int fin) {
    if (inicio <= fin) { // 0 ≤ inicio ≤ fin

        int indicePivote = particionar(arreglo, inicio, fin);

        quickSortAux(arreglo, inicio, indicePivote - 1);

 
        quickSortAux(arreglo, indicePivote + 1, fin);


    }
}

        /**
     * Particiona el arreglo alrededor de un pivote, reorganizando los elementos
     * menores o iguales al pivote a su izquierda y los mayores a su derecha.
     * 
     * @param arreglo el arreglo a ordenar
     * @param inicio  índice inicial del subarreglo
     * @param fin     índice final del subarreglo
     * @return el índice donde quedó el pivote
     */
    public static <T extends Comparable<T>> int particionar(T[] arreglo, int inicio, int fin) {
        T pivote = arreglo[fin];
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {
            if (arreglo[j].compareTo(pivote) <= 0) {
                i++;
                intercambio(arreglo, i, j);
            }
        }
        intercambio(arreglo, i + 1, fin);
        return i + 1;
    }

        /**
     * Intercambia dos elementos en un arreglo.
     * 
     * @param arreglo el arreglo donde se realizará el intercambio
     * @param i       índice del primer elemento
     * @param j       índice del segundo elemento
     */
    public static <T> void intercambio(T[] arreglo, int i, int j) {
        T temp = arreglo[i];
        arreglo[i] = arreglo[j];
        arreglo[j] = temp;
    }
}
