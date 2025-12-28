import java.util.Scanner;

public class Lesson_6_getting_input_exercises {
    public static void main(String[] args) {
        // a
        Scanner scan = new Scanner(System.in);

        System.out.println("what is your favourite food: ");
        String fav_food = scan.nextLine();

        System.out.println("your favourite food is: " + fav_food);

        // b

        scan = new Scanner(System.in);

        System.out.println("type an integer: ");
        int int_1 = scan.nextInt();

        System.out.println("type another integer: ");
        int int_2 = scan.nextInt();

        int int_prod = int_1 * int_2;
        double pow = Math.pow(int_1, int_2);

        System.out.println(int_1 + " * " + int_2 + " = " + int_prod);

        // c
        System.out.println(int_1 + " ^ " + int_2 + " = " + pow);

        // d

        scan = new Scanner(System.in);

        System.out.println("enter the radius of a spehere: ");
        double r = scan.nextDouble();

        double sa = 4 * Math.PI * Math.pow(r, 2);
        double v = 4.0 / 3 * Math.PI * Math.pow(r, 3);

        System.out.println("a sphere with radius " + r + " has a surface area of " + sa + " and a volume of " + v);

        // e
        scan = new Scanner(System.in);

        System.out.println("enter triangle side a: ");
        double a = scan.nextDouble();

        System.out.println("enter triangle side b: ");
        double b = scan.nextDouble();

        double c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

        System.out.println("a triangle with side a = " + a + " b = " + b + " will have a hypotnuse of " + c);

        scan.close();
    }
}
