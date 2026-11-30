
public class Ejercicio15 {
    public static void main(String[] args) {

        int[] numeros = {20, 5, 30, 12, 3, 25, 10};
        int aux;

        for (int i = 0; i < 7; i++) {
            for (int j = i + 1; j < 7; j++) {

                if (numeros[i] < numeros[j]) {
                    aux = numeros[i];
                    numeros[i] = numeros[j];
                    numeros[j] = aux;
                }

            }
        }

        for (int i = 0; i < 7; i++) {
            System.out.println((i + 1) + "   " + numeros[i]);
        }

    }
}
