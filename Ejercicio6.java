
public class Ejercicio6 {
    public static void main(String[] args) {

        int[] numeros = {2, 4, 5, 7, 8, 10, 12, 15, 17, 20};
        int contador = 0;

        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0) {
                contador++;
            }
        }

        System.out.println("Cantidad de numeros pares: " + contador);

    }
}
