import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class lesson_19_error_handling_exersices {
    public static void main(String[] args) {
        // a
        Scanner scan = new Scanner(System.in);
        double radius = 0;

        while (true) {
            System.out.print("enter the radius of a circle: ");
            try {
                radius = scan.nextDouble();

                if (radius >= 0) {
                    break;
                } else {
                    System.out.println("radius must be >= 0");
                }

            } catch (InputMismatchException e) {
                System.out.println("invalid input, not a positive number");
                scan.next();
            }
        }

        double area = Math.PI * Math.pow(radius, 2);
        System.out.println("a circle with radius " + radius + " has area " + String.format("%.2f", area));

        // b
        ArrayList<Double> testScores = new ArrayList<>();
        double score = 0;
        scan = new Scanner(System.in);

        while (true) {
            while (true) {
                System.out.print("enter your test scores (-1 to finish): ");
                try {
                    score = scan.nextDouble();
                    if (score <= 100) {
                        break;
                    } else {
                        System.out.println("score cant be more than 100");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("invalid input, not a number");
                    scan.next();
                }
            }

            if (score < 0) {
                break;
            } else {
                testScores.add(score);
            }
        }

        for (int i = 0; i < testScores.size(); i++) {
            System.out.println("score " + (i + 1) + ") " + String.format("%.2f", testScores.get(i)) + "%");
        }

        // c
        ArrayList<Integer> evenNums = new ArrayList<>();
        int num = 0;
        scan = new Scanner(System.in);
        Boolean run = true;

        while (true) {
            System.out.print("enter an even number (q) to quit: ");
            try {
                num = scan.nextInt();
            } catch (InputMismatchException e) {
                break;
            }

            if (num % 2 == 0) {
                evenNums.add(num);
            } else {
                System.out.println("num cant be odd");
            }

        }

        for (int i = 0; i < evenNums.size(); i++) {
            System.out.print(evenNums.get(i) + "  ");
        }

    }

}
