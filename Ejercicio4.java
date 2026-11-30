
public class Ejercicio4 {
    public static void main(String[] args) {

        int[] numeros = {20, 45, 60, 95, 30};
        int mayor = numeros[0];

        for (int i = 0; i < 5; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        System.out.println("El numero mayor es: " + mayor);

    }
}
