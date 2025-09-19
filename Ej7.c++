#include <iostream>
using namespace std;

// Función para mostrar el arreglo
void mostrarArreglo(int arr[], int n) {
    for (int i = 0; i < n; i++) {
        cout << arr[i] << " ";
    }
    cout << endl;
}

// Función de ordenamiento burbuja
void burbuja(int arr[], int n) {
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

int main() {
    int numeros[] = {5, 3, 8, 1, 2};
    int n = sizeof(numeros) / sizeof(numeros[0]);

    cout << "Arreglo original:" << endl;
    mostrarArreglo(numeros, n);

    burbuja(numeros, n);

    cout << "\nArreglo ordenado (Burbuja):" << endl;
    mostrarArreglo(numeros, n);

    return 0;
}