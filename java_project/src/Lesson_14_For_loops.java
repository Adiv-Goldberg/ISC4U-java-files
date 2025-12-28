import java.util.Scanner;

public class Lesson_14_For_loops {
    public static void main(String[] args) {
        // a
        Scanner scan = new Scanner(System.in);

        System.out.print("enter a minimum integer: ");
        int minNum = scan.nextInt();

        System.out.print("enter a maximum integer: ");
        int maxNum = scan.nextInt();

        for (int i = minNum; i <= maxNum; i += 1) {
            System.out.print(i + ", ");
        }

        // b
        System.out.println();
        for (int i = minNum; i <= maxNum; i += 2) {
            System.out.print(i + ", ");
        }

        // c
        System.out.println();
        for (int i = 100; i > 0; i -= 5) {
            System.out.print(i + ", ");
        }

        // d
        System.out.println();

        System.out.print("enter an integer: ");
        int intNum = scan.nextInt();

        int numDivs = 0;
        for (int i = (intNum / 2); i > 1; i -= 1) {
            if (intNum % i == 0) {
                System.out.print(i + ", ");
                numDivs += 1;
            }
        }
        System.out.println();
        System.out.println("there are " + numDivs + " divisors");

        // e

        // a
        int userSum = 0;
        int userHand = 0;

        int computerSum = 0;
        int computerHand = 0;

        for (int i = 0; i < 10; i += 1) {
            userHand = (int) (Math.random() * 10 + 1);
            computerHand = (int) (Math.random() * 10 + 1);

            userSum += userHand;
            computerSum += computerHand;

            System.out.println("card " + i + " - User: " + userHand + " | CPU: " + computerHand);
        }

        System.out.println("User total: " + userSum);
        System.out.println("CPU total: " + computerSum);

        if (userSum > computerSum) {
            System.out.println("User wins");
        } else if (userSum < computerSum) {
            System.out.println("computer wins");
        } else {
            System.out.println("its a tie");
        }

        // b
        userSum = 0;
        computerSum = 0;
        System.out.print("User cards: ");
        for (int i = 0; i < 10; i += 1) {
            userHand = (int) (Math.random() * 10 + 1);

            userSum += userHand;

            System.out.print(" " + userHand + " ");
        }

        System.out.println();
        System.out.println("User total: " + userSum);
        System.out.print("CPU cards: ");
        for (int i = 0; i < 10; i += 1) {
            computerHand = (int) (Math.random() * 10 + 1);

            computerSum += computerHand;

            System.out.print(" " + computerHand + " ");
        }

        System.out.println();
        System.out.println("CPU total: " + computerSum);

        if (userSum > computerSum) {
            System.out.println("User wins");
        } else if (userSum < computerSum) {
            System.out.println("computer wins");
        } else {
            System.out.println("its a tie");
        }

        // f
        scan = new Scanner(System.in);
        while (true) {
            userSum = 0;
            computerSum = 0;
            for (int i = 0; i < 10; i += 1) {
                userHand = (int) (Math.random() * 10 + 1);
                computerHand = (int) (Math.random() * 10 + 1);

                userSum += userHand;
                computerSum += computerHand;

                System.out.println("card " + i + " - User: " + userHand + " | CPU: " + computerHand);
            }

            System.out.println("User total: " + userSum);
            System.out.println("CPU total: " + computerSum);

            if (userSum > computerSum) {
                System.out.println("User wins");
            } else if (userSum < computerSum) {
                System.out.println("computer wins");
            } else {
                System.out.println("its a tie");
            }

            System.out.print("enter to keep playing or (q) to quit: ");
            String keepPlay = (scan.nextLine() + " ").toLowerCase().substring(0, 1);

            if (keepPlay.equals("q")) {
                break;
            }
        }

        // g
        System.out.println();
        scan = new Scanner(System.in);

        System.out.print("how many terms of fibbonci? ");
        int numTerms = scan.nextInt();

        int num1 = -1;
        int num2 = 1;
        int total = 0;

        for (int i = 0; i < numTerms; i += 1) {
            total = num1 + num2;
            num1 = num2;
            num2 = total;

            System.out.print(total + ", ");
        }

    }
}
