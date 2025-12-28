import java.util.Scanner;

public class Lesson_6_getting_input {
    public static void main(String[] args) {
        // creates a new Scanner object which can take in keyboard input
        Scanner scan = new Scanner(System.in);

        // first output the question prompt:
        System.out.println("Enter your name: ");

        String name = scan.nextLine();
        // user's input gets stored in the variable "name".

        // output their name
        System.out.println("Hello, " + name);

        // reset the scanner to take in a new data type
        scan.close();
        scan = new Scanner(System.in);

        // now let's take in an integer
        System.out.println("Enter an integer: ");
        int num1 = scan.nextInt();
        System.out.println("your integer is " + num1);

        // or a double...
        scan.close();
        scan = new Scanner(System.in);
        double num2 = scan.nextDouble();
        System.out.println(num2 + " squared is " + num2 * num2);

        scan.close();

    }

}
