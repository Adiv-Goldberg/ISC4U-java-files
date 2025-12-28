import java.util.InputMismatchException;
import java.util.Scanner;

public class Lesson_19_error_handling {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = 0;
        while (true) {
            System.out.println("Enter a number between 1 and 10: ");
            try {
                num = scan.nextInt();
                if ((num >= 1) && (num <= 10)) {
                    break;
                } else {
                    System.out.println("number must be between 1 and 10.");
                }
            } catch (InputMismatchException e) {
                System.out.println("inappropriate input, please try again");
                scan.next(); // this clears the scanner input / needs to be here
            }
        }
        System.out.println("your number is: " + num);
    }

}
