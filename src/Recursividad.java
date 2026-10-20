import java.util.HashMap;
import java.util.Map;

public class Recursividad {
    public static void main(String[] args) {
     /*
        int[] arr = {7,15,30,45, 50};

        for (int i = 0; i < arr.length; i++) {
            long startTime = System.nanoTime();
            System.out.println("Fibonacci de " + arr[i] + ":" + fibbonacci(arr[i]));
            long endTime = System.nanoTime();
            System.out.println("Tiempo de búsqueda: " + (endTime - startTime) / 1000000.0 + " ms");
        }
        for (int i = 0; i < arr.length; i++) {
            long startTime = System.nanoTime();
            System.out.println("Fibonacci de " + arr[i] + ":" + fib(arr[i]));
            long endTime = System.nanoTime();
            System.out.println("Tiempo de búsqueda: " + (endTime - startTime) / 1000000.0 + " ms");
        }

*/
        int[] a = {20,21,22,23, 24,25,26,27,28,29,30};
        System.out.println(  buscar(a, 30, 0,a.length-1));


    }

    private static int factorial(int n) {
        if (n == 1) {
            return 1;
        }else  {
            return n*  factorial(n-1);

        }

    }

    public static int fibbonacci(int n) {
        if (n == 0) {
            return 0;
        }else if (n == 1) {
            return 1;
        }else {
            return fibbonacci(n-1) + fibbonacci(n-2);
        }
    }

    public static int suma(int n) {
        if (n == 0) {
            return 0;
        }
        return n + suma(n-1);
    }

    static Map<Integer, Long> memo = new HashMap<>();
    public static long fib(int n) {
        if (n <= 1) {
            return n;
        }
        Long guardado = memo.get(n);
        if (guardado != null){
            return guardado;
        }
        long result = fib(n-1) + fib(n-2);
        memo.put(n,result);
        return result;

    }

    public static int buscar(int[] a, int x, int ini, int fin){
        if (ini > fin){
            return -1;
        }
        int mid = (ini + fin)/2;
        if (a[mid] == x){
            return mid;
        }
        if (x < a[mid]){
            return buscar(a, x, ini, mid -1);
        }

        return buscar(a, x, mid+1, fin);
    }
}
