using System;

class Burbuja {
    static void MostrarArreglo(int[] arr) {
        foreach (int num in arr)
            Console.Write(num + " ");
        Console.WriteLine();
    }

    static void OrdenarBurbuja(int[] arr) {
        int temp;
        for (int i = 0; i < arr.Length - 1; i++) {
            for (int j = 0; j < arr.Length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    static void Main() {
        Console.Write("¿Cuántos números deseas ordenar? ");
        int n = int.Parse(Console.ReadLine());

        int[] numeros = new int[n];
        for (int i = 0; i < n; i++) {
            Console.Write("Número " + (i + 1) + ": ");
            numeros[i] = int.Parse(Console.ReadLine());
        }

        Console.WriteLine("\nArreglo original:");
        MostrarArreglo(numeros);

        OrdenarBurbuja(numeros);

        Console.WriteLine("\nArreglo ordenado:");
        MostrarArreglo(numeros);
    }
}
