/**
 * Ejercicio 04: 
Con el objetivo practicar el uso del ciclo repetitivo for, se propone que dado un límite, se presenten las siguientes figuras. Por ejemplo si el límite es 4:
 * @author John Jimenez
 * @version 1.0
 */
public class Ejercicio_04 {
    public static void main(String[] args) {
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int sumatoria = 0, arriba = 0, abajo = 0;
        double promedio = 0;
        for (int num : arreglo) {
            sumatoria += num;
        }
        promedio = sumatoria / arreglo.length;
        for (int num : arreglo) {
            if (num > promedio) {
                arriba++;
            } else {
                abajo++;
            }
            System.out.println("Arriba de " + promedio + " hay: " + arriba);
            System.out.println("Abajo de " + promedio + " hay: " + abajo);
        }
    }
}