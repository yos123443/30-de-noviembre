
import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] numeros = {5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55, 60, 65, 70, 75};

        System.out.print("Ingrese un numero: ");
        int buscar = entrada.nextInt();

        boolean encontrado = false;

        for (int i = 0; i < 15; i++) {
            if (numeros[i] == buscar) {
                System.out.println("El numero se encuentra en la posicion " + (i + 1));
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Numero no encontrado");
        }

    }
}
