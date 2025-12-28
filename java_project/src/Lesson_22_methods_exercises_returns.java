import java.util.Scanner;

public class Lesson_22_methods_exercises_returns {
    private static int add(int n1, int n2) {
        int sum = n1 + n2;
        return sum;
    }

    private static int subtract(int n1, int n2) {
        int dif = n1 - n2;
        return dif;
    }

    private static int multiply(int n1, int n2) {
        int prod = n1 * n2;
        return prod;
    }

    private static double divide(int n1, int n2) {
        double quotient = (double) (n1) / n2;
        return quotient;
    }

    private static double getCircleArea(double radius) {
        double area = Math.PI * Math.pow(radius, 2);
        return area;
    }

    private static double hypot(double a, double b) {
        double hypot = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
        return hypot;
    }

    private static double perim(double w, double l) {
        double perim = 2 * (w + l);
        return perim;
    }

    private static double getConeArea(double radius, double height) {
        double area = Math.PI * Math.pow(radius, 2) * height;
        return area;
    }

    private static String coinToss() {
        int flipNum = (int) (Math.random() * 2);

        if (flipNum == 0) {
            return "H";
        } else {
            return "T";
        }
    }

    private static boolean isEligible(String pob, int age) {
        if (age >= 18 && pob.toLowerCase().substring(0, 3).equals("can")) {
            return true;
        } else {
            return false;
        }
    }

    public static int randInt(int min, int max) {
        int num = (int) (Math.random() * (max - min + 1) + min);
        return num;
    }

    private static int[] randarray(int min, int max) {
        int arraySize = randInt(min, max);

        int[] array = new int[arraySize];

        for (int i = 0; i < arraySize; i++) {
            array[i] = randInt(min, max);
        }

        return array;
    }

    public static String formatDouble(double value, int decimals) {
        String decString = "%." + decimals + "f";
        String doub = String.format(decString, value);
        return doub;
    }

    public static void main(String[] args) {
        // 1
        Scanner scan = new Scanner(System.in);

        System.out.print("What is the first number: ");
        int num1 = scan.nextInt();

        System.out.print("What is the second number: ");
        int num2 = scan.nextInt();

        int sum = add(num1, num2);
        System.out.println("The sum is " + sum);

        int difference = subtract(num1, num2);
        System.out.println("The difference is " + difference);

        int product = multiply(num1, num2);
        System.out.println("The product is " + product);

        double quotient = divide(num1, num2);
        System.out.println("The quotient is " + quotient);

        // 2
        scan = new Scanner(System.in);

        System.out.print("enter radius: ");
        double radius = scan.nextDouble();

        double area = getCircleArea(radius);

        System.out.println("area: " + area);

        // 3
        scan = new Scanner(System.in);

        System.out.print("enter Side A: ");
        double sideA = scan.nextDouble();

        System.out.print("enter Side B: ");
        double sideB = scan.nextDouble();

        double sideC = hypot(sideA, sideB);

        System.out.println("hypotenuse: " + sideC);

        // 4
        scan = new Scanner(System.in);

        System.out.print("enter width of a rectangle: ");
        double width = scan.nextDouble();

        System.out.print("enter length of a rectangle: ");
        double length = scan.nextDouble();

        double perim = perim(width, length);

        System.out.println("perimeter: " + perim);

        // 5

        scan = new Scanner(System.in);

        System.out.print("enter radius of a cone: ");
        double coneRadius = scan.nextDouble();

        System.out.print("enter height of a cone: ");
        double coneHeight = scan.nextDouble();

        double coneArea = getConeArea(coneRadius, coneHeight);

        System.out.println("area: " + coneArea);

        // 6

        String coinToss = coinToss();

        System.out.println("coin toss result: " + coinToss);

        // 7
        scan = new Scanner(System.in);

        System.out.print("what country were you born in: ");
        String country = scan.nextLine();

        System.out.print("how old are you: ");
        int age = scan.nextInt();

        boolean isEligible = isEligible(country, age);

        if (isEligible) {
            System.out.println("you are eligible");
        } else {
            System.out.println("you are NOT eligible");
        }

        // 8
        scan = new Scanner(System.in);

        System.out.print("What is the min number: ");
        int minNum = scan.nextInt();

        System.out.print("What is the max number: ");
        int maxNum = scan.nextInt();

        int randNum = randInt(minNum, maxNum);

        System.out.println("random number between is: " + randNum);

        // 9
        scan = new Scanner(System.in);

        System.out.print("What is the min number: ");
        minNum = scan.nextInt();

        System.out.print("What is the max number: ");
        maxNum = scan.nextInt();

        int[] radnIntArray = randarray(minNum, maxNum);

        for (int i = 0; i < radnIntArray.length; i++) {
            System.out.print(radnIntArray[i] + " ");
        }
        System.out.println();

        // 10
        scan = new Scanner(System.in);

        System.out.print("enter a double: ");
        double doub = scan.nextDouble();

        System.out.print("how many decimal places to round to: ");
        int places = scan.nextInt();

        String roundedNum = formatDouble(doub, places);

        System.out.println("rounded: " + roundedNum);

    }
}
