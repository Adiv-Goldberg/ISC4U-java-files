import java.util.Arrays;

public class Lesson_21_2Darrays {
    public static void main(String[] args) {
        int[] x = new int[] { 1, 2, 3, 4, 5 };
        // row of an array

        int[][] table = new int[3][5];

        table = new int[][] { { 1, 2, 3, 4, 5 }, { 6, 7, 8, 9, 10 }, { 11, 12, 13, 14, 15 } };
        // 3 rows 5 collumns

        System.out.println("# of rows: " + table.length);
        System.out.println("# of cols: " + table[0].length);

        // lazy output
        for (int i = 0; i < table.length; i++) { // iterate through rows
            System.out.println(Arrays.toString(table[i]));
        }

        System.out.println();

        // fill table with random ints
        for (int i = 0; i < table.length; i++) {
            for (int j = 0; j < table[0].length; j++) {
                table[i][j] = (int) (Math.random() * 10 + 1);
            }
        }

        // output table
        for (int i = 0; i < table.length; i++) {
            for (int j = 0; j < table[0].length; j++) {
                System.out.print(table[i][j] + " ");
            }
            System.out.println();
        }
    }
}
