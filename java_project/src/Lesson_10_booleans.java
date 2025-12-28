public class Lesson_10_booleans {
    public static void main(String[] args) {
        boolean b1 = 5 >= 3; // true
        boolean b2 = "a".equals("b"); // fasle
        boolean b3 = !"a".equals("b"); // true

        boolean b4 = 'a' < 'c'; // true

        // and - &&
        // or - ||

        // if statement
        double grade = 75;
        if (grade >= 80) { // Boolean expressions go in brackets ()
            System.out.println("you made the honour roll!");
        } else if (grade >= 50) {
            System.out.println("you passed");
        } else {
            System.out.println("you failed");
        }
    }
}
