import java.sql.SQLOutput;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {

        //Задача 1
        int [] integer =  new int[]{1,2,3} ;
        double [] fractional = new double[]{1.57, 7.654, 9.986} ;
        String [] textBased = new String[2];
        textBased[0] = "Java";
        textBased[1] = "is the best";

        //Задача 2
        System.out.println("Задача 2");
        for (int i = 0; i < integer.length-1; i++) {
            System.out.print(integer[i] + ", ");
            }
                System.out.print(integer[integer.length - 1]);

        System.out.println();
        System.out.println(Arrays.toString(fractional));

        for (int i = 0; i < textBased.length-1; i++) {
            System.out.print(textBased[i] + ", ");
        }
                System.out.print(textBased[textBased.length-1]);

        System.out.println();
        //Задача 3
        System.out.println("Задача 3");
        for (int i=integer.length-1; i >= 0; i--) {
            if (i != 0) {
                System.out.print(integer[i] + ", ");
            } else {
                System.out.print(integer[i]);
            }
        }
        System.out.println();
        for (int i=fractional.length-1; i >= 0; i--) {
            if (i != 0) {
                System.out.print(fractional[i] + ", ");
            } else {
                System.out.print(fractional[i]);
            }
        }
        System.out.println();
        for (int i=textBased.length-1; i >= 0; i--) {
            if (i != 0) {
                System.out.print(textBased[i] + ", ");
            } else {
                System.out.print(textBased[i]);
            }
        }

        System.out.println();
        //Задача 4
        System.out.println("Задача 4");
        for (int i = 0; i < integer.length; i++) {
            if (integer[i] % 2  == 1) {
                ++integer[i];
            }
            System.out.print(integer[i]+ " ");
        }

        }

    }
