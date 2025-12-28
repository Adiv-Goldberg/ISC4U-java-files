public class Lesson3_output_datatypes {
    public static void main(String[] args) {
        // tell java the data type
        int x = 57;
        System.out.println("your integer is " + x);

        // a float but with more presicion
        double z = 0.99;
        System.out.println("the double is " + z);

        // decimal number
        float y = 0.1f; // need f since double is default
        System.out.println("your float is " + y);

        // a char is a single character, use single quotes
        char c = 'L';
        System.out.println("your character is " + c);

        // a string is a sequence of chars, uses double quotes
        String s = "sequence";
        System.out.println("your string is " + s);
    }

}
