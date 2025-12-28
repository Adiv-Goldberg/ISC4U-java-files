import java.util.Scanner;

public class methods {
    public static double inputDouble(String text) {
        while (true) {
            Scanner scan = new Scanner(System.in);
            System.out.print(text);

            try {
                double input = scan.nextDouble();
                return input;
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a double.");
            }
        }
    }

    public static int inputInt(String text, int min, int max) {
        while (true) {
            Scanner scan = new Scanner(System.in);
            System.out.print(text);

            try {
                int input = scan.nextInt();

                if (input < min || input > max) {
                    System.out.println("Input must be between " + min + " and " + max);
                } else {
                    return input;
                }

            } catch (Exception e) {
                System.out.println("Invalid input. Please enter an integer between " + min + " and " + max + ".");
            }
        }
    }

    public static void main(String[] args) {
        double dub = inputDouble("enter a double: ");

        System.out.println(dub);

        int intbw = inputInt("enter int btw 5-10: ", 5, 10);

        System.out.println(intbw);

    }
}
