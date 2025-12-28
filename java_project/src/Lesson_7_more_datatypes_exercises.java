import java.util.Scanner;

public class Lesson_7_more_datatypes_exercises {
    public static void main(String[] args) {
        // a
        // String pi = "3.1415";
        // int int_pi = Integer.parseInt(pi);
        // doesnt work because its trying to convert the string into an integer when the
        // string cannot be represented as an integer. it should use Float.parseFloat

        // b
        Scanner scan = new Scanner(System.in);

        System.out.println("give a 3 digit number: ");
        int int1 = scan.nextInt();
        String str1 = Integer.toString(int1);

        System.out.println("give another 3 digit number: ");
        int int2 = scan.nextInt();
        String str2 = Integer.toString(int2);

        System.out.println("the combined number is: " + str1 + str2);

        // c
        System.out.println("enter a number from 0-9: ");
        int num1 = scan.nextInt();
        String s1 = Integer.toString(num1);

        System.out.println("enter another number from 0-9: ");
        int num2 = scan.nextInt();
        String s2 = Integer.toString(num2);

        System.out.println("the combined number is: " + s1 + s2);

        scan.close();
    }
}
