import java.util.Scanner;

public class Lesson_9_math_class_exercises {
    public static void main(String[] args) {
        // 1
        Scanner scan = new Scanner(System.in);

        System.out.println("enter a decimal number: ");
        double num = scan.nextDouble();

        // a
        System.out.println("the original number is " + num);

        // b
        System.out.println("the cube of the number is " + Math.pow(num, 3));

        // c
        double randNum = Math.random() * num;
        System.out.println("a random number between 0 and the number is " + randNum);

        // d
        int randNumInt = (int) Math.round(randNum);
        System.out.println("the random number rounded to an integer is " + randNumInt);

        // 2
        // a
        double equation1 = Math.abs(-4 + Math.sqrt(Math.max(2, 3) * Math.ceil(2.8)));
        double equation2 = Math.pow((3.0 / 4) + Math.pow(2.0 / 5, 4), 1.0 / 3);
        System.out.println("the answer to equation 1 is " + equation1);
        System.out.println("the answer to equation 2 is " + equation2);

        // 3
        System.out.println("enter a number: ");
        double num1 = scan.nextDouble();

        System.out.println("enter another number: ");
        double num2 = scan.nextDouble();

        double numEquation = Math.abs(Math.min(num1, num2) + 10);
        System.out.println("the absoulute value of 10 + the lower of the 2 inputed numbers is " + numEquation);
    }
}
