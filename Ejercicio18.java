
public class Ejercicio18 {
    public static void main(String[] args) {

        int[] arreglo1 = {5, 10, 15, 20, 25};
        int[] arreglo2 = {30, 35, 40, 45, 50};

        int[] resultado = new int[10];

        for (int i = 0; i < 5; i++) {
            resultado[i] = arreglo1[i];
        }

        for (int i = 0; i < 5; i++) {
            resultado[i + 5] = arreglo2[i];
        }

        for (int i = 0; i < 10; i++) {
            System.out.print(resultado[i] + " ");
        }

    }
}
