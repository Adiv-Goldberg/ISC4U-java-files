import java.util.Scanner;

public class arrays_and_loops_practice {
    public static void main(String[] args) {
        // 1
        Scanner scan = new Scanner(System.in);

        // a/b/c

        while (true) {
            scan = new Scanner(System.in);

            System.out.print("pick a multipler (0 to quit): ");
            int mult = scan.nextInt();

            if (mult == 0) {
                break;
            }

            System.out.print("pick a highest value (0 to quit): ");
            int maxNum = scan.nextInt();

            if (maxNum == 0) {
                break;
            }

            scan = new Scanner(System.in);

            System.out.println("do you want to switch the multiplier and highest value (y/n): ");
            String doSwitch = scan.nextLine().substring(0, 1).toLowerCase();

            if (doSwitch.equals("y")) {
                int placeHolder = mult;
                mult = maxNum;
                maxNum = placeHolder;
            }

            for (int i = 0; i < maxNum; i++) {
                System.out.println(mult + " x " + (i + 1) + " = " + ((i + 1) * mult));
            }
        }

        // 2
        scan = new Scanner(System.in);

        System.out.print("how many random nums to generate: ");
        int numNums = scan.nextInt();

        System.out.print("min value for numbers (int): ");
        int minInt = scan.nextInt();

        System.out.print("max value for numbers (int): ");
        int maxInt = scan.nextInt();

        // a
        int[] randNums = new int[numNums];

        for (int i = 0; i < numNums; i++) {
            randNums[i] = (int) (Math.random() * (maxInt - minInt + 1) + minInt);
        }

        for (int i = 0; i < numNums; i++) {
            System.out.print(randNums[i] + " ");
            if ((i + 1) % 12 == 0 || (i + 1) == numNums) {
                System.out.println();
            }
        }

        // b
        int minRand = maxInt;
        int maxRand = 0;

        for (int i = 0; i < numNums; i++) {
            if (randNums[i] > maxRand) {
                maxRand = randNums[i];
            } else if (randNums[i] < minRand) {
                minRand = randNums[i];
            }
        }

        int dif = maxRand - minRand;
        System.out.println("Highest: " + maxRand + " Lowest: " + minRand + " Difference: " + dif);

        // c
        int numOverDif = 0;

        for (int i = 0; i < numNums; i++) {
            if (randNums[i] > dif) {
                numOverDif++;
            }
        }

        double rateOverDif = (double) (numOverDif) / numNums;

        System.out.println(String.format("%.2f", rateOverDif * 100)
                + "% of numbers are more than difference of the largest and smallest number");

        // d

        scan = new Scanner(System.in);

        System.out.print("which number to reroll: ");

        int numToRoll = scan.nextInt();

        for (int i = 0; i < numNums; i++) {
            if (randNums[i] == numToRoll) {
                randNums[i] = (int) (Math.random() * (maxInt - minInt + 1) + minInt);
            }
        }

        for (int i = 0; i < numNums; i++) {
            System.out.print(randNums[i] + " ");
            if ((i + 1) % 12 == 0 || (i + 1) == numNums) {
                System.out.println();
            }
        }

    }
}
