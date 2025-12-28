public class Lesson_9_math_class {
    public static void main(String[] args) {
        double x = 0.65;
        int i = (int) Math.round(x); // int cast needed since round outpiuts a long
        System.out.println(x + ", " + i);

        // random

        double rand = Math.random(); // random number 0 to 1
        double randTo10 = 10 * Math.random(); // 0-10
        double rand1To10 = 9 * Math.random() + 1; // 1-10

        System.out.println("0-1 " + rand + ", 0-10 " + randTo10 + ", 1-10 " + rand1To10);

        // die roll
        int roll = (int) (Math.random() * 6) + 1; // int
        System.out.println("roll: " + roll);

        // integer between 2 values

        int minVal = 10;
        int maxVal = 20;

        int randBetween = (int) (Math.random() * (maxVal - minVal + 1)) + minVal;

        System.out.println(randBetween);
    }
}
