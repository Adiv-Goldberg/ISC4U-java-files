import java.util.Scanner;

public class Lesson_11_if_statements_exercises {
    public static void main(String[] args) {
        // 1
        Scanner scan = new Scanner(System.in);

        System.out.println("input a number: ");
        double num = scan.nextDouble();

        if (num < 10) {
            System.out.println("less than 10");
        } else if (Math.abs(num) < 100) {
            System.out.println("double digits");
        } else if (Math.abs(num) < 1000) {
            System.out.println("hundres");
        } else if (Math.abs(num) < 10000) {
            System.out.println("thousands");
        } else {
            System.out.println("thats just big!");
        }

        // 2
        int grade = (int) (Math.random() * 61 + 40);
        System.out.println("the grade is " + grade + "%");

        if (grade > 90) {
            System.out.println("A+");
        } else if (grade > 80) {
            System.out.println("A");
        } else if (grade > 70) {
            System.out.println("B");
        } else if (grade > 60) {
            System.out.println("C");
        } else if (grade > 50) {
            System.out.println("D");
        } else {
            System.out.println("F");
        }

        // 3
        scan = new Scanner(System.in);

        System.out.println("enter the width of a rectangle: ");
        double width = scan.nextDouble();

        System.out.println("now enter its length: ");
        double length = scan.nextDouble();

        double perim = 2 * (length + width);
        System.out.println("the perimeter is " + perim);

        if (perim > 100) {
            System.out.println("too large");
        } else if (perim < 50) {
            System.out.println("too small");
        } else {
            System.out.println("good choice");
        }

        // 4
        scan = new Scanner(System.in);

        System.out.println("what grade are you in: ");
        int gradeYear = scan.nextInt();

        scan = new Scanner(System.in);

        System.out.println("enter your grade average: ");
        double gradeAvg = scan.nextDouble();

        if ((gradeYear <= 10 && gradeAvg > 85) || (gradeYear >= 11 && gradeAvg > 90)) {
            System.out.println("You won the award! ");
        } else {
            System.out.println("you didnt win the award");
        }

    }
}
