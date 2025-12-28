import java.util.Scanner;

public class Lesson_21_2darrays_exersices {
    public static void main(String[] args) {
        // 1/2

        String[][] names = new String[][] { { "sam", "bob", "tom" }, { "smith", "johnson", "martin" },
                { "red", "blue", "green" } };

        // output table
        for (int i = 0; i < names.length; i++) {
            for (int j = 0; j < names[0].length; j++) {
                System.out.print(names[i][j] + " | ");
            }
            System.out.println();
        }

        // 3
        Scanner scan = new Scanner(System.in);

        System.out.print("what collumn to print: ");
        int colChoice = scan.nextInt();

        System.out
                .println("name: " + names[0][colChoice] + " " + names[1][colChoice] + " color: " + names[2][colChoice]);

        // 4

        System.out.print("enter # of rows: ");
        int numRows = scan.nextInt();

        System.out.print("enter # of cols: ");
        int numCols = scan.nextInt();

        int[][] randNums = new int[numRows][numCols];

        for (int i = 0; i < randNums.length; i++) {
            for (int j = 0; j < randNums[0].length; j++) {
                randNums[i][j] = (int) (Math.random() * 101);
            }
        }

        for (int i = 0; i < randNums.length; i++) {
            int avg = 0;
            for (int j = 0; j < randNums[0].length; j++) {
                System.out.print(randNums[i][j] + ", ");
                avg += randNums[i][j];
            }
            avg /= (int) (randNums[0].length);
            System.out.println("Avg: " + avg);
        }

        System.out.println();

        // 5

        String[][] symbols = new String[5][5];

        for (int i = 0; i < symbols.length; i++) {
            for (int j = 0; j < symbols[0].length; j++) {
                symbols[i][j] = "*";
            }
        }

        while (true) {
            for (int i = 0; i < symbols.length; i++) {
                for (int j = 0; j < symbols[0].length; j++) {
                    System.out.print(symbols[i][j] + " ");
                }
                System.out.println();
            }

            // rows
            scan = new Scanner(System.in);

            System.out.println("what row to change (-1 to quit): ");
            int choiceRow = scan.nextInt();

            if (choiceRow < 0) {
                break;
            } else {
                scan = new Scanner(System.in);
                System.out.println("change to what: ");
                String choiceSymb = scan.nextLine();

                for (int i = 0; i < symbols[choiceRow].length; i++) {
                    symbols[choiceRow][i] = choiceSymb;
                }
            }

            for (int i = 0; i < symbols.length; i++) {
                for (int j = 0; j < symbols[0].length; j++) {
                    System.out.print(symbols[i][j] + " ");
                }
                System.out.println();
            }

            // colls

            scan = new Scanner(System.in);

            System.out.println("what collumn to change (-1 to quit): ");
            int choiceCol = scan.nextInt();

            if (choiceCol < 0) {
                break;
            } else {
                scan = new Scanner(System.in);
                System.out.println("change to what: ");
                String choiceSymb = scan.nextLine();

                for (int i = 0; i < symbols.length; i++) {
                    symbols[i][choiceCol] = choiceSymb;
                }
            }

        }

        // 6

        // a
        int[][] numByRow = new int[5][5];

        for (int i = 0; i < numByRow.length; i++) {
            for (int j = 0; j < numByRow[0].length; j++) {
                numByRow[i][j] = i + 1;
            }
        }

        for (int i = 0; i < numByRow.length; i++) {
            for (int j = 0; j < numByRow[0].length; j++) {
                System.out.print(numByRow[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();

        // b

        int[][] numBycol = new int[5][5];

        for (int i = 0; i < numBycol.length; i++) {
            for (int j = 0; j < numBycol[0].length; j++) {
                numBycol[i][j] = j + 1;
            }
        }

        for (int i = 0; i < numBycol.length; i++) {
            for (int j = 0; j < numBycol[0].length; j++) {
                System.out.print(numBycol[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();

        // c

        String[][] gridX = new String[5][5];

        for (int i = 0; i < gridX.length; i++) {
            for (int j = 0; j < gridX[0].length; j++) {
                if ((i % 2 == 0 && j % 2 == 0) || (i % 2 == 1 && j % 2 == 1)) {
                    gridX[i][j] = "X";
                } else {
                    gridX[i][j] = "";
                }
            }
        }

        for (int i = 0; i < gridX.length; i++) {
            for (int j = 0; j < gridX[0].length; j++) {
                System.out.print(gridX[i][j] + " ");
            }
            System.out.println();
        }

    }
}
