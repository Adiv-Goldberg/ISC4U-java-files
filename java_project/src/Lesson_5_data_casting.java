public class Lesson_5_data_casting {
    public static void main(String[] args) {
        int a = 3;
        int b = 4;
        double c = (double) a / b;
        System.out.println(a + " / " + b + " = " + c);

        System.out.println("");

        float f = 3 / 4; // integer division - f will be 0.0
        System.out.println("f: " + f);
        double d = 3.0 / 4; // .0 converts it to double
        System.out.println("d: " + d);
        float g = 3f / 4f; // float division - g will be 0.75
        System.out.println("g: " + g);
        int i = (int) (3f / 4f); // does float division, but then casts as an integer
        System.out.println("i: " + i);

        System.out.println("");

        int int_1 = 5;
        int int_2 = 3;
        double int_ans = (double) int_1 / int_2;
        System.out.println(int_1 + " / " + int_2 + " = " + int_ans);

        double db_1 = 3.6;
        double db_2 = 7.1;
        int db_ans = (int) (db_1 / db_2);
        System.out.println(db_1 + " / " + db_2 + " = " + db_ans);

    }
}
