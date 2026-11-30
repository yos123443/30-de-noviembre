
public class Ejercicio16 {
    public static void main(String[] args) {

        int[] numeros = {50, 90, 70, 85, 30, 60};

        int mayor = numeros[0];
        int segundoMayor = Integer.MIN_VALUE;

        for (int i = 0; i < 6; i++) {

            if (numeros[i] > mayor) {
                segundoMayor = mayor;
                mayor = numeros[i];
            } else if (numeros[i] > segundoMayor && numeros[i] < mayor) {
                segundoMayor = numeros[i];
            }

        }

        System.out.println("Mayor: " + mayor);
        System.out.println("Segundo mayor: " + segundoMayor);

    }
}
