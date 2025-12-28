import java.util.Scanner;

public class Lesson_16_arrays_exersices {
    public static void main(String[] args) {
        // a
        int[] nums = new int[] { 5, 4, 2, 1, 5 };

        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();

        // b
        String[] foods = new String[] { "apple", "banana", "pear", "watermelon", "grape" };

        for (int i = 0; i < foods.length; i++) {
            System.out.print("food " + (i + 1) + ":  " + foods[i] + " ");
        }
        System.out.println();

        // c
        double[] doubles = new double[5];

        for (int i = 0; i < doubles.length; i++) {
            doubles[i] = 4 * Math.random() + 3;
            System.out.print("num " + (i + 1) + ":  " + doubles[i] + " ");

        }
        System.out.println();

        // d
        int[] squares = new int[10];

        for (int i = 0; i < squares.length; i++) {
            squares[i] = (int) (Math.pow(i + 1, 2));
            System.out.print(squares[i] + " ");
        }
        System.out.println();

        // e
        int[] mults = new int[10];

        for (int i = 0; i < mults.length; i++) {
            mults[i] = 2 * i;
            System.out.print(mults[i] + " ");

        }
        System.out.println();

        // f/g
        Scanner scan = new Scanner(System.in);

        System.out.println("how many multiples of 2: ");
        int numMults = scan.nextInt();
        int multSum = 0;

        int[] userMults = new int[numMults];

        for (int i = 0; i < userMults.length; i++) {
            userMults[i] = 2 * i;
            System.out.print(userMults[i] + " ");
            multSum += userMults[i];

        }
        System.out.println();
        System.out.println("sum: " + multSum);

    }
}
