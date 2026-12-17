import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
public class NewClass {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        Random ale = new Random();
        int numsB[] =  new int[15];
        for (int i = 0; i < numsB.length; i++) {
            numsB[i] = ale.nextInt(11);
        }
        /*for (int i = 0; i < numsB.length; i++) {
            System.out.println("Nota ("+(i+1)+") ="+numsB[i]);
        }*/
        int sumatoria = 0;
        System.out.println("Valores del arreglo numsB " + Arrays.toString(numsB));
        for (int num : numsB) {
            sumatoria = sumatoria + num;
        }
        int promedio = sumatoria/numsB.length;
        for (int i = 0; i < numsB.length; i++) {
            
        }
    }
}
