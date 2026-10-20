package javaapplication1;

import java.util.HashMap;
import java.util.Map;

class Nodo {
    int expediente;
    String nombre;
    Nodo izquierda;
    Nodo derecha;
    public Nodo(int expediente,String nombre ) {
        this.expediente = expediente;
        this.nombre = nombre;
        this.izquierda = null;
        this.derecha = null;
    }
}
class ArbolBinNombres{




}

class ArbolBinario {
    Nodo raiz;
    public ArbolBinario() {
        this.raiz = null;
    }
    public void insertar(int expediente, String nombre) {
        raiz = insertarRecursivo(raiz, expediente, nombre );
    }
    private Nodo insertarRecursivo(Nodo nodo, int expediente, String nombre) {
        if (nodo == null) {
            return new Nodo(expediente, nombre);
        }
        if (expediente < nodo.expediente) {
            nodo.izquierda = insertarRecursivo(nodo.izquierda, expediente, nombre);
        } else if (expediente > nodo.expediente) {
            nodo.derecha = insertarRecursivo(nodo.derecha, expediente, nombre);
        }
        return nodo;
    }
    public void preOrden() {
        preOrdenRecursivo(raiz);
    }

    private void preOrdenRecursivo(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.expediente + " ");
            preOrdenRecursivo(nodo.izquierda);
            preOrdenRecursivo(nodo.derecha);
        }
    }
    public void inOrden(){
        inOrdenRecursivo(raiz);
    }
    private void inOrdenRecursivo(Nodo nodo){
        if(nodo != null){
            inOrdenRecursivo(nodo.izquierda);
            System.out.println(nodo.expediente + "");
            inOrdenRecursivo(nodo.derecha);
        }
    }
}

public class Recursividad {
    static Map<Integer, Long> memo = new HashMap<>();
    public static void main(String[] args) {
        // Tiempo inicial
        //int[] arr = {7, 15, 30, 45, 50};
        /*
        long startTime = System.nanoTime();
        for (int i = 0; i < arr.length; i++) {
            long sTime = System.nanoTime();
            System.out.println("Fibonacci de " + arr[i] + ": " + fib(arr[i]));
            long endTime = System.nanoTime();
            System.out.println("Tiempo de ejecución: " + (endTime - sTime) / 1000000.0 + " ms");
        }
        for (int i = 0; i < arr.length; i++) {
            long sTime = System.nanoTime();
            System.out.println("Fibonacci de " + arr[i] + ": " + fib(arr[i]));
            long endTime = System.nanoTime();
            System.out.println("Tiempo de ejecución: " + (endTime - sTime) / 1000000.0 + " ms");
        }*/
        //System.out.println("Factorial de 32: " + factorial(32));
        // Tiempo final
        int[] array = {20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 49, 67, 10, 77};
        int x = 30;
        int indice = buscar(array, x, 0, array.length - 1);
        if (indice != -1) {
            System.out.println("Elemento " + x + " encontrado en el índice: " + indice);
        } else {
            System.out.println("Elemento " + x + " no encontrado.");
        }

        //creacion de Arbol Binario
        ArbolBinario ArbolB = new ArbolBinario();
        for (int a : array) {
            ArbolB.insertar(20, "valeria");
        }
        ArbolB.preOrden();
    }
    public static long fib(int n) {
        if (n <= 1) return n;
        Long guardado = memo.get(n);
        if (guardado != null) return guardado;
        long resultado = fib(n - 1) + fib(n - 2);
        memo.put(n, resultado);
        return resultado;
    }
    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * factorial(n - 1);
        }
    }
    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }
    static int buscar(int[] a, int x, int inicio, int fin) {
        if (inicio > fin) {
            return -1; // No encontrado
        }
        int medio = (inicio + fin) / 2;
        if (a[medio] == x) {
            return medio; // Elemento encontrado
        } else if (a[medio] > x) {
            return buscar(a, x, inicio, medio - 1); // Buscar en la mitad izquierda
        } else {
            return buscar(a, x, medio + 1, fin); // Buscar en la mitad derecha
        }
    }
}
