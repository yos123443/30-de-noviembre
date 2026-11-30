
public class Ejercicio5 {
    public static void main(String[] args) {

        int[] numeros = {20, 15, 8, 4, 30};
        int menor = numeros[0];

        for (int i = 0; i < 5; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println("El numero menor es: " + menor);

    }
}
