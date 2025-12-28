public class Lesson_5_math_exercises {
        public static void main(String[] args) {
                // 1
                double x = 12;
                double y = 17;

                double sum = x + y;
                double difference = x - y;
                double product = x * y;
                double quotient = x / y;
                double power = Math.pow(x, y);

                String output = "x = " + x + ", y = " + y + ", the sum is: " + sum + ", the difference is:" + difference
                                + ", the product is: " + product + ", the quotient is: " + quotient + ", the power is: "
                                + power;
                System.out.println(output);

                System.out.println("");
                // 2

                double r = 5.5;
                double pi = 3.14159265;
                double area = pi * Math.pow(r, 2);
                double circumfrence = 2 * pi * r;

                System.out.println(
                                "a circle with radius " + r + " has an area of " + area + " and a circumfrence of "
                                                + circumfrence);

                System.out.println("");
                // 3

                double length = 6;
                double width = 4;

                double perim = 2 * (length + width);
                double rect_area = length * width;

                System.out.println(
                                "a rectangle with sides " + length + " and " + width + " has an area of " + rect_area
                                                + " and a perimeter of " + perim);

                System.out.println("");
                // 4

                double a = 3;
                double b = 4;
                double c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

                System.out.println("the hypotnuse of a triangle with sides " + a + " and " + b + " is " + c);

                System.out.println("");
                // 5

                double h_cone = 10;
                double r_cone = 5;

                double cone_sa = pi * r_cone * (r_cone + Math.sqrt(Math.pow(h_cone, 2) + Math.pow(r_cone, 2)));
                double volume = pi * Math.pow(r_cone, 2) * h_cone / 3; // doing 1/3 will give integer rounding error
                                                                       // (0), needs 1.0/3 or 1d/3

                System.out
                                .println("a cone with height " + h_cone + " and radius " + r_cone
                                                + " has a surface area of " + cone_sa
                                                + " and has a volume of " + volume);

        }

}
