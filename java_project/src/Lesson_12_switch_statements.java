import java.util.Scanner;

public class Lesson_12_switch_statements {
    public static void main(String[] args) {
        // 1
        Scanner scan = new Scanner(System.in);

        System.out.println("enter a letter grade in: ");
        String grade = scan.nextLine().toUpperCase();

        switch (grade) {
            case "A":
                System.out.println("90%-100%");
                break;
            case "B":
                System.out.println("80%-89%");
                break;
            case "C":
                System.out.println("65%-79%");
                break;
            case "D":
                System.out.println("50%-64%");
                break;
            case "F":
                System.out.println("less than 50%");
                break;

            default:
                System.out.println("invalid input");
                break;
        }

        // 2

        int roll1 = (int) (Math.random() * 6 + 1);
        System.out.println("roll 1 is " + roll1);

        int roll2 = (int) (Math.random() * 6 + 1);
        System.out.println("roll 2 is " + roll2);

        int sumRoll = roll1 + roll2;

        switch (sumRoll) {
            case 7:
            case 11:
                System.out.println("winner");
                break;
            case 6:
                System.out.println("not bad");
                break;
            case 2:
                System.out.println("snake eyes");
                break;
            default:
                System.out.println("loser");
                break;
        }

        // 3
        if (sumRoll == 7 || sumRoll == 11) {
            System.out.println("winner");
        } else if (sumRoll == 6) {
            System.out.println("not bad");
        } else if (sumRoll == 2) {
            System.out.println("snake eyes");
        }

        if (roll1 == roll2) {
            System.out.println("doubles");
        }

        if (roll1 <= 3 && roll2 <= 3) {
            System.out.println("under 4s");
        } else if (roll1 >= 4 && roll2 >= 4) {
            System.out.println("over 3s");
        } else {
            System.out.println("over under");
        }

        if (roll1 % 2 == 0 && roll2 % 2 == 0) {
            System.out.println("evens");
        } else if (roll1 % 2 == 1 && roll2 % 2 == 1) {
            System.out.println("odds");
        } else {
            System.out.println("even/odd");
        }

        // 4
        // a
        scan = new Scanner(System.in);

        System.out.println("enter your age: ");
        int age = scan.nextInt();

        if (age >= 18) {
            System.out.println("you can vote");
        } else {
            System.out.println("you cant vote");
        }

        // b
        scan = new Scanner(System.in);

        System.out.println("do you have job experience (y/n): ");
        String exp = scan.nextLine();

        if (exp.substring(0, 1).toLowerCase().equals("y")) {
            if (age >= 16) {
                System.out.println("your suitable for a job");
            } else {
                System.out.println("your not suitable for a job because you are under 16");
            }
        } else if (age >= 16) {
            System.out.println("your not suitable for a job because you dont have experience");
        } else {
            System.out.println("your not suitable for a job because you dont have experience and your under 16");
        }

        // c
        int randInt = (int) (Math.random() * 101);

        scan = new Scanner(System.in);

        System.out.println("enter a random positive integer: ");
        int userInt = scan.nextInt();

        System.out.println("that is your number, my number is " + randInt);

        if (userInt < randInt) {
            if (userInt < randInt * 0.5) {
                System.out.println("you number is less than half of mine");
            } else if (userInt > randInt * 0.5) {
                System.out.println("you number is more than half of mine");
            } else {
                System.out.println("your number is exactly half of mine");
            }
        } else if (userInt == randInt) {
            System.out.println("our numbers are equal");
        } else {
            System.out.println("your number is more than mine");
        }

    }
}
