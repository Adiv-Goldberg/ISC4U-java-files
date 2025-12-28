import java.util.Scanner;

public class Lesson_22_methods {
    private static void greet_name(String name) {
        System.out.println("Hello, " + name + ", it's wonderful to see you!");
    }

    private static void perimeter(double length, double width) {
        double perim = 2 * length + 2 * width;
        System.out.println("the perimeter is " + perim + " units");
    }

    private static void greet() {
        Scanner scan = new Scanner(System.in);
        System.out.println("What is your name? ");
        String name = scan.nextLine();
        System.out.println("Hello, " + name + ", it's wonderful to see you!");
    }

    public static void main(String[] args) {
        greet();

        Scanner scan = new Scanner(System.in);
        System.out.println("What is your name? ");
        String name = scan.nextLine();
        greet_name(name);
    }

}
