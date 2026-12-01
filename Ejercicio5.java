package arreglosymatrices;

import java.util.Scanner;

/**
 * @author Sneider Josue Rogel Carrión
 */
public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[12];
        int valor;

        for (int i = 0; i < numeros.length; i++) {
            do {
                System.out.print("Ingrese un numero positivo para la posicion " + i + ": ");
                valor = entrada.nextInt();
            } while (valor <= 0);

            numeros[i] = valor + i;
        }

        System.out.println("Arreglo modificado:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }
    }
}
