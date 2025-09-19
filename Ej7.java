import java.util.Scanner;

public class Ej7 {
    
    // Método para mostrar el arreglo
    public static void mostrarArreglo(int arr[]) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Método de ordenamiento burbuja
    public static void burbuja(int arr[]) {
        int n = arr.length;
        int temp;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Intercambio
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos números deseas ordenar? ");
        int n = sc.nextInt();

        int numeros[] = new int[n];

        // Ingreso de números por el usuario
        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.println("\nArreglo original:");
        mostrarArreglo(numeros);

        burbuja(numeros);

        System.out.println("\nArreglo ordenado (Burbuja):");
        mostrarArreglo(numeros);

        sc.close();
    }
}
