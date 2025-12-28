import java.util.Scanner;

public class Lesson_16_arrays_assesments {
    public static void main(String[] args) {
        // a
        double[] testScores = new double[3];

        Scanner scan = new Scanner(System.in);

        double avg = 0;

        for (int i = 0; i < testScores.length; i++) {
            System.out.print("enter score: " + (i + 1) + ": ");
            testScores[i] = scan.nextDouble();
            avg += testScores[i];
        }

        avg /= testScores.length;
        System.out.println("the average is: " + avg);

        // b

        double[] manyTestScores = new double[10];

        scan = new Scanner(System.in);

        double manyAvg = 0;

        int len = manyTestScores.length;

        for (int i = 0; i < manyTestScores.length; i++) {
            System.out.print("enter score: " + (i + 1) + " (-1 to quit): ");
            double score = scan.nextDouble();
            if (score >= 0) {
                manyTestScores[i] = score;
                manyAvg += manyTestScores[i];
            } else {
                len = i;
                break;
            }

        }

        manyAvg /= len;
        System.out.println("the average is: " + manyAvg);

        // c
        int[] phoneNums = new int[10];

        for (int i = 0; i < phoneNums.length; i++) {
            phoneNums[i] = (int) (Math.random() * 9999999);
        }

        String[] names = new String[] { "bob", "mike", "jack", "sam", "rob", "alex", "dave", "sarah", "james", "jon" };

        scan = new Scanner(System.in);

        while (true) {
            System.out.print("enter a numer (0-9) (-1 to quit): ");
            int phoneIndex = scan.nextInt();

            if (phoneIndex >= 0) {
                System.out.println("name: " + names[phoneIndex] + ", phone numer: " + phoneNums[phoneIndex]);
            } else {
                break;
            }

        }

        // d

        scan = new Scanner(System.in);

        double[] userScores = new double[3];
        String[] userScoreStrs = new String[3];

        int userScoresLen = userScores.length;

        for (int i = 0; i < userScores.length; i++) {
            System.out.print("enter a number (-1 to quit): ");
            double userScore = scan.nextDouble();
            if (userScore >= 0) {
                userScores[i] = userScore;

                userScoreStrs[i] = " (" + i + ") " + userScore;
                System.out.print("your array is:");
                for (int j = 0; j <= i; j++) {
                    System.out.print(userScoreStrs[j]);
                }
                System.out.println();

            } else {
                userScoresLen = i;
                break;
            }
        }

        while (true) {
            scan = new Scanner(System.in);

            System.out.println("do you want to modify (m) or quit (q): ");
            String choice = scan.nextLine();

            if (!(choice.toLowerCase().startsWith("q"))) {
                scan = new Scanner(System.in);

                System.out.print("modify which number: ");
                int modNum = scan.nextInt();

                scan = new Scanner(System.in);

                System.out.print("change value: " + userScores[modNum] + " to: ");
                double changeNum = scan.nextDouble();
                userScores[modNum] = changeNum;
                userScoreStrs[modNum] = " (" + modNum + ") " + changeNum;

                System.out.print("your array is:");
                for (int j = 0; j < userScoresLen; j++) {
                    System.out.print(userScoreStrs[j]);
                }
                System.out.println();

            } else {
                break;
            }
        }

        // e
        int[] rolls = new int[100];
        int[] rollNums = new int[11];

        for (int i = 0; i < rolls.length; i++) {
            int roll1 = (int) (Math.random() * 6 + 1);
            int roll2 = (int) (Math.random() * 6 + 1);
            rolls[i] = roll1 + roll2;
            rollNums[rolls[i] - 2]++;

        }

        for (int i = 0; i < 11; i++) {
            System.out.println("A " + (i + 2) + " was rolled " + rollNums[i] + " times. ");
        }

    }
}
