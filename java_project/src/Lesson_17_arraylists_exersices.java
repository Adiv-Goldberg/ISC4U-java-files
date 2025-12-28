import java.util.ArrayList;
import java.util.Scanner;

public class Lesson_17_arraylists_exersices {
    public static void main(String[] args) {

        // a
        ArrayList<Integer> ints = new ArrayList<>();

        for (int i = 10; i <= 20; i++) {
            ints.add(i);
        }

        System.out.println("original list:");
        for (int i = 0; i < ints.size(); i++) {
            System.out.print(ints.get(i) + " ");
        }
        System.out.println();

        // b
        for (int i = 0; i < ints.size(); i++) {
            if (ints.get(i) % 2 == 0) {
                ints.set(i, 0);
            }
        }

        System.out.println("evens changed to 0:");
        for (int i = 0; i < ints.size(); i++) {
            System.out.print(ints.get(i) + " ");
        }
        System.out.println();

        // c

        for (int i = 0; i < ints.size(); i++) {
            if (ints.get(i) % 2 == 1) {
                ints.remove(i);
            }
        }

        System.out.println("odds removed:");
        for (int i = 0; i < ints.size(); i++) {
            System.out.print(ints.get(i) + " ");
        }
        System.out.println();

        // e
        ArrayList<String> foods = new ArrayList<>();

        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.print("enter your favorite food or (q) to quit: ");
            String food = scan.nextLine();

            if (food.toLowerCase().startsWith("q")) {
                break;
            } else {
                foods.add(food);
            }
        }

        System.out.println("your foods are:");
        for (int i = 0; i < foods.size(); i++) {
            System.out.print((i + 1) + ") " + foods.get(i) + " ");
        }
        System.out.println();

        // f
        ArrayList<Double> testScores = new ArrayList<>();

        scan = new Scanner(System.in);

        while (true) {
            System.out.print("enter your test scores (-1 to finish): ");
            double score = scan.nextDouble();

            if (score < 0) {
                break;
            } else {
                testScores.add(score);
            }
        }

        double testSum = 0;
        for (int i = 0; i < testScores.size(); i++) {
            testSum += testScores.get(i);
        }
        double testAvg = testSum / testScores.size();
        System.out.println("your test average is: " + String.format("%.1f", testAvg) + "%");

    }
}
