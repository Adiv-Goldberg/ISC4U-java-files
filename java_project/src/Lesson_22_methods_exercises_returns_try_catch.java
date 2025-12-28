import java.util.Scanner;

public class Lesson_22_methods_exercises_returns_try_catch {
    public static boolean isNumeric(String str) {
        try {
            Double.valueOf(str);
            return true;
        } catch (Exception e) {
            return false;
        }

    }

    private static void print(String str) {
        System.out.println(str);
    }

    private static double randInt(int min, int max) {
        double num = (Math.random() * (max - min) + min);
        return num;
    }

    private static double addArray(double[] dubs) {
        double sum = 0;
        for (int i = 0; i < dubs.length; i++) {
            sum += dubs[i];
        }

        return sum;
    }

    private static double avgArray(double[] dubs) {
        double sum = 0;
        for (int i = 0; i < dubs.length; i++) {
            sum += dubs[i];
        }

        return (sum / dubs.length);
    }

    public static void main(String[] args) {

        // 1
        Scanner scan = new Scanner(System.in);
        System.out.println("enter a string: ");
        String str = scan.nextLine();

        boolean isNum = isNumeric(str);
        if (isNum) {
            System.out.println("input was a number");
        } else {
            System.out.println("input was not a number");
        }

        // 2
        scan = new Scanner(System.in);
        System.out.println("enter a string: ");
        str = scan.nextLine();

        print(str);

        // 3
        scan = new Scanner(System.in);

        System.out.print("What is the min number: ");
        int minNum = scan.nextInt();

        System.out.print("What is the max number: ");
        int maxNum = scan.nextInt();

        double randNum = randInt(minNum, maxNum);

        System.out.println("random number between is: " + randNum);

        // 4
        double[] nums = new double[] { 1, 2, 3, 4, 5 };

        double dubSum = addArray(nums);

        print("the sum of the array is " + dubSum);

        // 5
        double dubAvg = avgArray(nums);

        print("the sum of the array is " + dubAvg);

    }
}
