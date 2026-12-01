package arreglosymatrices;

import java.util.Scanner;

/**
 * @author Sneider Josue Rogel Carrión
 */
public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        int suma = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Ingrese el valor [" + i + "][" + j + "]: ");
                matriz[i][j] = entrada.nextInt();
                suma = suma + matriz[i][j];
            }
        }

        System.out.println("Suma total de los elementos: " + suma);
    }
}
