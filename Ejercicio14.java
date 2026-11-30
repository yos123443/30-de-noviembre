
public class Ejercicio14 {
    public static void main(String[] args) {

        int[] numeros = {20, 5, 30, 12, 3, 25, 10};

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 6; j++) {

                if (numeros[j] > numeros[j + 1]) {
                    int aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;
                }

            }
        }

        for (int i = 0; i < 7; i++) {
            System.out.println(numeros[i]);
        }

    }
}
