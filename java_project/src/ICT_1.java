/*
 * Program: In Class Task.
 * Author: Adiv Goldberg
 * Date created: 2025-12-03
 * Date last edited: 2025-12-03
 */

import java.util.Scanner;

public class ICT_1 {
    public static void main(String[] args) {
        // 1/2/3
        Scanner scan = new Scanner(System.in);

        System.out.println("welcome to fizzbuzz");

        while (true) {
            // receive input for max number
            System.out.print("enter an integer to count up to (0 to quit): ");
            int maxInt = scan.nextInt();

            // quit if user enters 0
            if (maxInt == 0) {
                break;
            }

            // lists for both num and strings, nums, and strings
            int[] fizzBuzzAll = new int[maxInt];

            int[] fizzBuzzNums = new int[maxInt];
            String[] fizzBuzzStrs = new String[maxInt];

            int numFizzBuzz = 0;
            int numNums = 0;

            // iterate from 1 to max number
            for (int i = 1; i < maxInt + 1; i++) {
                // says if fizz and/or buzz was printed for a given number
                boolean isFizzBuzz = false;

                // create string to print
                String outputStr = "";

                // if multiple of 5, add "fizz" to line
                if (i % 5 == 0) {
                    outputStr += "fizz";
                    isFizzBuzz = true;
                }

                // if multiple of 7, add "buzz" to line
                if (i % 7 == 0) {
                    outputStr += "buzz";
                    isFizzBuzz = true;
                }

                // if neither output the number to the line
                if (!isFizzBuzz) {
                    // number of numbers (not fizz/buzz/fizzbuzz)
                    numNums += 1;
                    fizzBuzzAll[i - 1] = i;
                    outputStr += i;

                    // store numbers in there own list (q4)
                    fizzBuzzNums[numNums - 1] = i;
                } else {
                    // find number of fizz/buzz/fizzbuzz
                    numFizzBuzz += 1;
                    // store strings in own list (q4)
                    fizzBuzzStrs[numFizzBuzz - 1] = outputStr;
                }

                // print output
                System.out.println(outputStr);
            }

            System.out.println("**************************************************");

            // output number of fizz/buzz/fizzbuzz
            System.out.println("the string fizz, buzz or fizzbuzz was said " + numFizzBuzz + " times.");

            // find and output percent of fizz/buzz/fizzbuzz compared to numbers
            double percentFizzBuzz = (double) (numFizzBuzz) * 100 / (maxInt - numFizzBuzz);
            System.out.println("the string fizz, buzz or fizzbuzz was said " + String.format("%.1f", percentFizzBuzz)
                    + "% of the time compared to numbers.");

            System.out.println("**************************************************");

            // output nums for q4
            System.out.print("numbers: ");
            for (int i = 0; i < (maxInt - numFizzBuzz); i++) {
                if ((i + 1) % 10 == 0) {
                    System.out.println();
                }

                System.out.print(fizzBuzzNums[i] + " ");
            }

            System.out.println();
            System.out.println();

            // output strings for q4
            System.out.print("strings: ");
            for (int i = 0; i < (numFizzBuzz); i++) {
                if ((i + 1) % 10 == 0) {
                    System.out.println();
                }

                System.out.print(fizzBuzzStrs[i] + " ");
            }

            System.out.println();
            System.out.println("**************************************************");

        }

    }
}
