
package com.mycompany.tarea2busquedaarreglo;

public class Tarea2BusquedaArreglo {


    public static void main(String[] args) {

        // 1. Crea un nuevo proyecto en Java para este programa.
        // (Este paso se hace en el entorno de desarrollo, por ejemplo en Eclipse o IntelliJ)

        // 2. Escribe un programa que incluya una matriz bidimensional con valores numéricos (3x3).
        int[][] matriz = {
            {4, 7, 2}, // Fila 0
            {9, 1, 5}, // Fila 1
            {3, 8, 6}  // Fila 2
        };

        // Fila que deseamos ordenar (por ejemplo, la fila 1)
        int filaAOrdenar = 1;

        // 4. Muestra la matriz original
        System.out.println("Matriz original:");
        mostrarMatriz(matriz);

        // 3. Implementa una función que ordene una fila específica en orden ascendente
        ordenarFila(matriz, filaAOrdenar);

        // 4. Muestra la matriz con la fila ordenada
        System.out.println("\n Matriz con la fila " + filaAOrdenar + " ordenada:");
        mostrarMatriz(matriz);
    }

    // Función que ordena una fila específica de la matriz usando Bubble Sort
    public static void ordenarFila(int[][] matriz, int fila) {
        int n = matriz[fila].length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (matriz[fila][j] > matriz[fila][j + 1]) {
                    // Intercambiar los valores
                    int temp = matriz[fila][j];
                    matriz[fila][j] = matriz[fila][j + 1];
                    matriz[fila][j + 1] = temp;
                }
            }
        }
    }

    // Función para mostrar la matriz
    public static void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(" " + matriz[i][j]);
            }
            System.out.println(); // Salto de línea por fila
        }
    }
}

