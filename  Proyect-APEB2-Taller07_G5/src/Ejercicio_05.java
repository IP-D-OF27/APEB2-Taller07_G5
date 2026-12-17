
import java.util.Arrays;

/**
 * Ejercicio 01: 
Con el objetivo practicar el uso del ciclo repetitivo for, se propone que dado un límite, se presenten las siguientes figuras. Por ejemplo si el límite es 4:
 * @author John Jimenez
 * @version 1.0
 */
public class Ejercicio_05 {
    public static void main(String[] args) {
        double[] promedios = {10, 10, 9.1, 7, 6.1, 4, 8};
        String[] estudiantes = {"Kimberly Gonzalez", "Mark Hogan", "Teresa Martinez", "Julia Johnson", "Mark Cook", "Jennifer Manning", "Juan Vasquez"};
        String[] promediosCualitativos = new String[7];
        for (int i = 0; i < promediosCualitativos.length; i++) {
            if (promedios[i] >= 0 && promedios[i] <= 5.9) {
                promediosCualitativos[i] = "\n" + estudiantes[i] + " Promedio: " + promedios[i] + " Promedio regular"; 
            } else if (promedios[i] >= 6 && promedios[i] <= 8.9) {
                promediosCualitativos[i] = "\n" + estudiantes[i] + " Promedio: " + promedios[i] + " Promedio bueno"; 
            } else if (promedios[i] >= 9 && promedios[i] <= 10) {
                promediosCualitativos[i] = "\n" + estudiantes[i] + " Promedio: " + promedios[i] + " Promedio sobresaliente"; 
            }
        }
        System.out.println("Reporte " + Arrays.toString(promediosCualitativos));
    }
}
/*
Reporte [
Kimberly Gonzalez Promedio: 10.0 Promedio sobresaliente, 
Mark Hogan Promedio: 10.0 Promedio sobresaliente, 
Teresa Martinez Promedio: 9.1 Promedio sobresaliente, 
Julia Johnson Promedio: 7.0 Promedio bueno, 
Mark Cook Promedio: 6.1 Promedio bueno, 
Jennifer Manning Promedio: 4.0 Promedio regular, 
Juan Vasquez Promedio: 8.0 Promedio bueno]
BUILD SUCCESSFUL (total time: 0 seconds)
*/