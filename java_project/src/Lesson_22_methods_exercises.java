import java.util.Scanner;

public class Lesson_22_methods_exercises {

    private static void favFoods(String f1, String f2, String f3) {
        System.out.println("food 1: " + f1);
        System.out.println("food 2: " + f2);
        System.out.println("food 3: " + f3);
    }

    private static void hypot(double a, double b) {
        double hypot = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

        System.out.println("hypotenuse: " + hypot);
    }

    private static void dieResults() {
        int roll1 = (int) (Math.random() * 6 + 1);
        int roll2 = (int) (Math.random() * 6 + 1);
        int rollSum = roll1 + roll2;

        System.out.println("roll1: " + roll1 + ", roll2: " + roll2);
        System.out.println("sum: " + rollSum);

        if (rollSum >= 7 && rollSum <= 11) {
            System.out.println("winner");
        } else if (rollSum == 6) {
            System.out.println("tie");
        } else if (rollSum == 2) {
            System.out.println("snake eyes");
        } else if (rollSum > 5) {
            System.out.println("greater than five");
        } else {
            System.out.println("less than 5");
        }

    }

    private static void isEligible(String pob, int age) {
        if (age >= 18 && pob.toLowerCase().substring(0, 3).equals("can")) {
            System.out.println("you are eligible");
        } else {
            System.out.println("you are NOT eligible");
        }
    }

    public static void main(String[] args) {
        // 1
        Scanner scan = new Scanner(System.in);

        System.out.print("enter food 1: ");
        String food1 = scan.nextLine();

        System.out.print("enter food 2: ");
        String food2 = scan.nextLine();

        System.out.print("enter food 3: ");
        String food3 = scan.nextLine();

        favFoods(food1, food2, food3);

        // 2
        scan = new Scanner(System.in);

        System.out.print("enter Side A: ");
        double sideA = scan.nextDouble();

        System.out.print("enter Side B: ");
        double sideB = scan.nextDouble();

        hypot(sideA, sideB);

        // 3
        dieResults();

        // 4
        scan = new Scanner(System.in);

        System.out.print("what country were you born in: ");
        String country = scan.nextLine();

        System.out.print("how old are you: ");
        int age = scan.nextInt();

        isEligible(country, age);

    }
}
