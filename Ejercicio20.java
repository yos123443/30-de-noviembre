
public class Ejercicio20 {
    public static void main(String[] args) {

        int[] numeros = {
            1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
            11, 12, 13, 14, 15, 16, 17, 18, 19, 20
        };

        int[] pares = new int[20];
        int[] impares = new int[20];

        int p = 0;
        int impar = 0;

        for (int i = 0; i < 20; i++) {

            if (numeros[i] % 2 == 0) {
                pares[p] = numeros[i];
                p++;
            } else {
                impares[impar] = numeros[i];
                impar++;
            }

        }

        System.out.println("Numeros pares:");

        for (int i = 0; i < p; i++) {
            System.out.print(pares[i] + " ");
        }

        System.out.println("\nNumeros impares:");

        for (int i = 0; i < impar; i++) {
            System.out.print(impares[i] + " ");
        }

    }
}
