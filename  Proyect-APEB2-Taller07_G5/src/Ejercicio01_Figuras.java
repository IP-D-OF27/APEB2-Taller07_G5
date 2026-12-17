/**
 * Ejercicio 01: 
Con el objetivo practicar el uso del ciclo repetitivo for, se propone que dado un límite, se presenten las siguientes figuras. Por ejemplo si el límite es 4:
 * @author John Jimenez
 * @version 1.0
 */
import java.util.Scanner;
public class Ejercicio01_Figuras {
    public static void main(String[] args) {
        int lim, lim2;
        Scanner tcl = new Scanner(System.in);
        System.out.println("Deme limite: ");
        lim = tcl.nextInt();
        for (int i = 1; i <= lim; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        System.out.println("Deme limite 2: ");
        lim2 = tcl.nextInt();
        
    }
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */