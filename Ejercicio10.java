
public class Ejercicio10 {
    public static void main(String[] args) {

        int[] numeros = {5, -2, 8, -4, 10, 3, -6, 7, 9, -1};

        int positivos = 0;
        int negativos = 0;

        for (int i = 0; i < 10; i++) {
            if (numeros[i] > 0) {
                positivos++;
            } else if (numeros[i] < 0) {
                negativos++;
            }
        }

        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);

    }
}
