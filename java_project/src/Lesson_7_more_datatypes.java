public class Lesson_7_more_datatypes {
    public static void main(String[] args) {
        // integer to string
        int a = 15;
        String s = Integer.toString(a);
        System.out.println("your integer is " + s);

        // float/double to string
        float pi = 3.14f;
        String sp = Float.toString(pi);
        System.out.println("your float is " + sp);

        // shortcut
        int n = 3;
        String s2 = "" + n;
        System.out.println("the number is " + s2);

        // String to float
        String pi2 = "3.1415";
        float float_pi = Float.parseFloat(pi2);
        System.out.println("pi is " + float_pi);

        // String to int
        String s3 = "5";
        int int_s = Integer.parseInt(s3);
        System.out.println("the int is " + int_s);

        double db = Double.parseDouble(s3);
    }
}
