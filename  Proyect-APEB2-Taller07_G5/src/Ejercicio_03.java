/**
 * Ejercicio 01: 
Con el objetivo practicar el uso del ciclo repetitivo for, se propone que dado un límite, se presenten las siguientes figuras. Por ejemplo si el límite es 4:
 * @author John Jimenez
 * @version 1.0
 */
import java.util.Arrays;
import java.util.Scanner;
public class Ejercicio_03 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int largo = 0;
        String marca;
        System.out.print("Cuantas marcas quiere ingresar?: ");
        largo = tcl.nextInt();
        String marcas [] = new String[largo];
        for (int i = 0; i < marcas.length; i++) {
            while (true) {                
                System.out.print("Dame marca: ");
                marca = tcl.next();
                char inicia = marca.charAt(0);
                if (inicia != 'A' && inicia != 'C' && inicia != 'T'){
                    break;
                }else{
                    System.out.println("Error Marca");
                }
            }
            marcas[i] = marca;
        }
        System.out.println(Arrays.toString(marcas));
    }
}
    