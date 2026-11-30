
import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] numeros = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};

        System.out.println("Antes:");

        for (int i = 0; i < 10; i++) {
            System.out.print(numeros[i] + " ");
        }

        System.out.print("\nIngrese el numero que desea eliminar: ");
        int eliminar = entrada.nextInt();

        int posicion = -1;

        for (int i = 0; i < 10; i++) {
            if (numeros[i] == eliminar) {
                posicion = i;
                break;
            }
        }

        if (posicion != -1) {

            int[] nuevo = new int[9];

            for (int i = 0, j = 0; i < 10; i++) {
                if (i != posicion) {
                    nuevo[j] = numeros[i];
                    j++;
                }
            }

            System.out.println("Despues:");

            for (int i = 0; i < 9; i++) {
                System.out.print(nuevo[i] + " ");
            }

        } else {
            System.out.println("Numero no encontrado");
        }

    }
}
