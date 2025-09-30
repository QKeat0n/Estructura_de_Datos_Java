package Estructura_de_Datos;
import java.util.TreeSet;
import java.util.TreeMap;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;
import java.util.PriorityQueue;

public class Datos_No_Lineales {
    public static void main(String[] args) {
        System.out.println("Estructuras de Datos No Lineales");

        // Arbol binario de ejemplo
        TreeSet<Integer> arbolBinario = new TreeSet<>();
        arbolBinario.add(10);
        arbolBinario.add(5);
        arbolBinario.add(20);
        System.out.println("Arbol binario (TreeSet): " + arbolBinario);

        // Arbol de busqueda (TreeMap)
        TreeMap<Integer, String> arbolBusqueda = new TreeMap<>();
        arbolBusqueda.put(1, "Uno");
        arbolBusqueda.put(2, "Dos");
        System.out.println("Arbol de busqueda (TreeMap): " + arbolBusqueda);

        // Grafo usando lista de adyacencia (HashMap de listas)
        Map<String, List<String>> grafo = new HashMap<>();
        grafo.put("A", Arrays.asList("B", "C"));
        grafo.put("B", Arrays.asList("A", "D"));
        grafo.put("C", Arrays.asList("A"));
        grafo.put("D", Arrays.asList("B"));
        System.out.println("Grafo (HashMap de listas): " + grafo);

        // Conjunto 
        Set<String> conjunto = new HashSet<>();
        conjunto.add("Elemento1");
        conjunto.add("Elemento2");
        System.out.println("Conjunto (HashSet): " + conjunto);

        // Heap (Segun la prioridad)
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        heap.add(3);
        heap.add(1);
        heap.add(2);
        System.out.println("Heap (Segun la prioridad): " + heap);
    }
}
