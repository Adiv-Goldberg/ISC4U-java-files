import java.util.Arrays;
import java.util.Scanner;

public class Lesson_16_arrays {
    public static void main(String[] args) {

        // hard code an array
        int[] x = new int[] { 5, 4, 2, 1, 5 };

        System.out.println(Arrays.toString(x));

        // empty array
        int[] y = new int[5]; // length 5

        for (int i = 0; i < x.length; i++) {
            System.out.print(x[i] + " ");
        }

        double[] scores = new double[3];

        Scanner scan = new Scanner(System.in);

        for (int i = 0; i < scores.length; i++) {
            System.out.println("enter score number " + (i + 1));
            scores[i] = scan.nextDouble();
        }

        System.out.println(Arrays.toString(scores));

        String[] colours = new String[] { "red", "green", "blue" };

    }
}
