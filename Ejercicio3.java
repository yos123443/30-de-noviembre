
public class Ejercicio3 {
    public static void main(String[] args) {

        int[] notas = {15, 16, 17, 14, 18};
        int suma = 0;
        double promedio;

        for (int i = 0; i < 5; i++) {
            suma = suma + notas[i];
        }

        promedio = (double) suma / 5;

        System.out.println("Suma de notas: " + suma);
        System.out.println("Promedio: " + promedio);

    }
}
