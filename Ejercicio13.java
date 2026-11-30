
import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] numeros = {8, 5, 8, 3, 8, 2, 8, 4, 5, 6};

        int contador = 0;

        System.out.print("Ingrese un numero: ");
        int buscar = entrada.nextInt();

        for (int i = 0; i < 10; i++) {
            if (numeros[i] == buscar) {
                contador++;
            }
        }

        System.out.println("El numero " + buscar + " aparece " + contador + " veces.");

    }
}
