import java.util.Scanner;

public class Lesson_13_while_loops_exersices {
    public static void main(String[] args) {

        // a
        Scanner scan = new Scanner(System.in);

        System.out.print("enter a double: ");
        double num = scan.nextDouble();

        scan = new Scanner(System.in);

        boolean run = true;

        while (run == true) {

            System.out.print("enter an integer (1,2, or 3): ");
            String intChoice = scan.nextLine();

            if (intChoice.equals("1")) {
                num *= 2;
                System.out.println(num);
            } else if (intChoice.equals("2")) {
                num *= 0.5;
                System.out.println(num);
            } else {
                run = false;
            }
        }

        // b
        run = true;
        scan = new Scanner(System.in);
        int counter = 0;
        int sum = 0;

        while (run == true) {

            System.out.print("enter a positive integer (-1 to quit): ");
            int intNum = scan.nextInt();

            if (intNum < 0) {
                run = false;
            } else {
                sum += intNum;
                counter += 1;
                System.out.println("this is the " + counter + " iteration and the number of " + intNum
                        + " brings the sum to " + sum);
            }
        }

        // c
        int randInt = (int) (Math.random() * 100 + 1);
        run = true;
        int guesses = 0;
        scan = new Scanner(System.in);

        while (run == true) {

            System.out.print("guess my number between 1-100: ");
            int guess = scan.nextInt();

            guesses += 1;

            if (guess == randInt) {
                System.out.println("you guessed my number in " + guesses + " guesses");
                run = false;
            } else if (guess > randInt) {
                System.out.println("my number is lower");
            } else {
                System.out.println("my number is higher");
            }

        }

        // d
        scan = new Scanner(System.in);
        run = true;
        int prevNum = -1;

        while (run == true) {
            System.out.print("enter a positive integer (-1 to quit): ");
            int curNum = scan.nextInt();

            if (curNum < 0) {
                run = false;
            } else if (prevNum > 0 && curNum % prevNum == 0) {
                System.out.println(curNum + " is divisible by the previous number " + prevNum);
            }

            prevNum = curNum;

        }

        // e
        scan = new Scanner(System.in);
        run = true;
        int userScore = 0;
        int computerScore = 0;

        while (run == true) {
            System.out.print("hit enter to start a round or (q) to quit: ");
            String choice = scan.nextLine();

            if (choice.toLowerCase().startsWith("q")) {
                System.out.println("the final score is you: " + userScore + ", computer: " + computerScore);
                run = false;
            } else {
                int computerNum = (int) (Math.random() * 10 + 1);
                System.out.println("the computers number is: " + computerNum);

                int userNum = (int) (Math.random() * 10 + 1);
                System.out.println("your number is: " + userNum);

                if (userNum > computerNum) {
                    userScore += 1;
                    System.out.println("you got the point");
                } else if (computerNum > userNum) {
                    computerScore += 1;
                    System.out.println("the computer got the point");
                }

                System.out.println("the score is you: " + userScore + ", computer: " + computerScore);
            }

        }

    }
}
