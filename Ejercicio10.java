package arreglosymatrices;

import java.util.Scanner;

/**
 * @author Sneider Josue Rogel Carrión
 */
public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[][] matriz = new int[3][5];
        int valor;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Ingrese el valor [" + i + "][" + j + "]: ");
                valor = entrada.nextInt();
                matriz[i][j] = valor + (i * j);
            }
        }

        System.out.println("Matriz modificada:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
