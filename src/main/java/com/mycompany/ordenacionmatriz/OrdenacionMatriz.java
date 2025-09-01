package com.mycompany.ordenacionmatriz;
import java.util.Arrays;
public class OrdenacionMatriz {

    public static void main(String[] args) {
        int[][] matriz = {
            {9, 3, 7},
            {4, 6, 2},
            {8, 5, 1}
        };

        int fila = 1;

        System.out.println("Matriz original:");
        imprimir(matriz);

        ordenarFilaBurbuja(matriz, fila);

        System.out.println("\nMatriz con la fila " + fila + " ordenada ascendente:");
        imprimir(matriz);
    }

    static void ordenarFilaBurbuja(int[][] matriz, int fila) {
        int n = matriz[fila].length;
        for (int i = 0; i < n - 1; i++) {
            boolean huboSwap = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (matriz[fila][j] > matriz[fila][j + 1]) {
                    int tmp = matriz[fila][j];
                    matriz[fila][j] = matriz[fila][j + 1];
                    matriz[fila][j + 1] = tmp;
                    huboSwap = true;
                }
            }
            if (!huboSwap) break;
        }
    }

    static void imprimir(int[][] matriz) {
        for (int[] fila : matriz) {
            System.out.println(Arrays.toString(fila));
        }
    }
}