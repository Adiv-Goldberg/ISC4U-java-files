/*
 * Program: pythagorean theorem solver
 * Author: Adiv Goldberg
 * Date created: 2025-11-25
 * Date last edited: 2025-11-26
 */

import java.util.InputMismatchException;
import java.util.Scanner;

public class pythagorean_theorem_assignment {
    public static void main(String[] args) {

        // decalre side lengths and other info
        double[] sides = new double[3];
        String[] sideLetters = new String[] { "A", "B", "C" };
        int numZeros = 0;
        int unkownSide = 0;

        Scanner scan = new Scanner(System.in);

        // welcome print statement
        System.out.println(
                "welcome to the pythagorean theorem solver, enter side length of 2 sides and the program will find the other");
        System.out.println("for the unkown side type 0");

        // iterate through sides for user to select
        for (int i = 0; i < sides.length; i++) {
            // while loop to ensure proper input
            while (true) {
                // if A or B werent selected as unkown, automatically select C as unkown
                if (i == sides.length - 1 && numZeros == 0) {
                    System.out.println("side C was automatically declared as the unkown side. ");
                    unkownSide = i;
                    break;
                }

                // ask user for side length for given side
                System.out.print("enter side " + sideLetters[i] + ": ");

                try {
                    sides[i] = scan.nextDouble();

                    // if selected as unkown side
                    if (sides[i] == 0) {
                        // increase the number of unkowns selected (numZeros)
                        numZeros += 1;

                        // set current side as unkown side if it wasnt previously set
                        if (numZeros > 1) {
                            System.out.println("invalid, unkown side was already selected");
                        } else {
                            unkownSide = i;
                            break;
                        }
                        // if the input is a positive number
                    } else if (sides[i] > 0) {
                        // if C isnt the largest side rasie an error
                        // (1-unkownSide) will return side A if the unkown side is B and B if A
                        if (i == sides.length - 1 && (sides[i] <= sides[1 - unkownSide])) {
                            System.out.println("invalid, side C must be bigger than both Side A and B");
                        } else {
                            // exit the input loop, the input is valid
                            break;
                        }
                        // if the input is a negative number raise an error
                    } else if (sides[i] < 0) {
                        System.out.println("invalid, number must be positive");
                    }

                    // if the input is not a number raise an error
                } catch (InputMismatchException e) {
                    System.out.println("invalid input, not a number");
                    scan.next();
                }
            }

        }

        // if the unkown side is C find hypotnuse with other 2 legs
        if (unkownSide == 2) {
            sides[unkownSide] = Math.sqrt(Math.pow(sides[0], 2) + Math.pow(sides[1], 2));
            // if the unkown side is not C find the unknown leg with hypotnuse and other leg
        } else {
            sides[unkownSide] = Math.sqrt(Math.pow(sides[2], 2) - Math.pow(sides[1 - unkownSide], 2));
        }

        // output unkown side
        System.out.println(
                "the unknown side " + sideLetters[unkownSide] + " is: " + String.format("%.2f", sides[unkownSide]));

    }
}
