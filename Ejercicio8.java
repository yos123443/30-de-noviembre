
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] numeros = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        int buscar;
        boolean encontrado = false;

        System.out.print("Ingrese un numero: ");
        buscar = entrada.nextInt();

        for (int i = 0; i < 10; i++) {
            if (numeros[i] == buscar) {
                encontrado = true;
            }
        }

        if (encontrado) {
            System.out.println("Numero encontrado");
        } else {
            System.out.println("Numero no encontrado");
        }

    }
}
