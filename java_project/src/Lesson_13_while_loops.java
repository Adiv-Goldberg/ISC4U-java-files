import java.util.Scanner;

public class Lesson_13_while_loops {
    public static void main(String[] args) {
        int i = 0;

        while (i <= 100) {
            System.out.print(i + ", ");
            i += 5;
            if (i == 55) {
                System.out.println("");
            }
        }

        /*
         * a) Make a program that asks the user to input a min and max number. Your
         * program should output
         * all the integers between those two numbers
         * b) Change (a) to output every other number (by adding 2 each time)
         * c) Output all multiples of 5, but in reverse, so it will count down from 100.
         */

        // a
        Scanner scan = new Scanner(System.in);

        System.out.println("enter a min integer");
        int minNum = scan.nextInt();

        System.out.println("enter a max integer");
        int maxNum = scan.nextInt();

        i = minNum;

        while (i <= maxNum) {
            System.out.print(i + ", ");
            i += 1;
        }

        // b
        System.out.println("");
        i = minNum;

        while (i <= maxNum) {
            System.out.print(i + ", ");
            i += 2;
        }

        // c
        System.out.println("");
        i = 100;

        while (i > 0) {
            System.out.print(i + ", ");
            i -= 5;
        }

        // d
        System.out.println("");
        i = minNum;

        while (i <= maxNum) {
            if (i % 3 == 0) {
                System.out.print(i + ", ");
            }
            i += 2;
        }

        // while loops with a boolean

        boolean keepPlaying = true;

        scan = new Scanner(System.in);

        while (keepPlaying) {
            System.out.print("hit enter to roll a die or (q) to quit: ");
            String choice = scan.nextLine();

            if (choice.toLowerCase().startsWith("q")) {
                keepPlaying = false;
            } else {
                int roll = (int) (Math.random() * 6 + 1);
                System.out.println(roll);
            }

        }

    }
}
