package Estructura_de_Datos;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;
import java.util.Queue;
import java.util.Deque;

public class Datos_Lineales {
    public static void main(String[] args) {
        System.out.println("Estructuras de Datos Lineales");

        // Arrays
        int[] array = {1, 2, 3, 4, 5};
        System.out.println("Array: " + Arrays.toString(array));

        // ArrayList
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);
        System.out.println("ArrayList: " + arrayList);

        // LinkedList
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("A");
        linkedList.add("B");
        linkedList.add("C");
        System.out.println("LinkedList: " + linkedList);

        // Stack
        Stack<Double> stack = new Stack<>();
        stack.push(1.1);
        stack.push(2.2);
        stack.push(3.3);
        System.out.println("Stack: " + stack);

        // Queue 
        Queue<Character> queue = new LinkedList<>();
        queue.add('X');
        queue.add('Y');
        queue.add('Z');
        System.out.println("Queue: " + queue);

        // Deque 
        Deque<String> deque = new LinkedList<>();
        deque.addFirst("Inicio");
        deque.addLast("Fin");
        System.out.println("Deque: " + deque);
    }
}
