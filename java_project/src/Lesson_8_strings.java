public class Lesson_8_strings {
    public static void main(String[] args) {
        // strings can be concatenated
        String s = "race";
        String s2 = "car";
        String s3 = s + s2;
        String s4 = s3 + "s are awesome";
        System.out.println(s4);
        // get the length of a string
        int s4_length = s4.length();
        System.out.println(s4 + " is " + s4_length + " letters long.");

        String s1 = "hello world";
        // .length() - getting the length of a string and returns int
        System.out.println(s1 + " is " + s1.length() + " characters long");
        // .charAt(char c) - returns the character at that location
        System.out.println(s1 + " starts with " + s1.charAt(0));
        System.out.println(s1 + " ends with " + s1.charAt(s1.length() - 1));
        // .startsWith(char c) - returns true or false if it starts with that char
        System.out.println(s1 + " starts with 'x'? " + s1.startsWith("x"));
        System.out.println(s1 + " starts with 'h'? " + s1.startsWith("h"));
        // .equals(String s) - true or false if it equals the given string
        System.out.println(s1 + " is the same as 'banana'? " + s1.equals("banana"));
        System.out.println(s1 + " is the same as 'hello world'? " + s1.equals("hello world"));
        // .equalsIgnoreCase(String s) - more useful version of the above that ignores
        // case
        System.out.println(s1 + "is the same as 'Hello World'? " + s1.equals("Hello World"));
        System.out.println(s1 + "is the same as 'Hello World' ignoring case? " +
                s1.equalsIgnoreCase("Hello World"));
        // .indexOf(char c) - returns the location index of the first time that char
        // appears
        System.out.println("x occurs at location: " + s1.indexOf("x")); // -1 not in the string
        System.out.println("l occurs at location: " + s1.indexOf("l"));
        // .replace(char c1, char c2) - replaces c1 with c2
        System.out.println("replace 'l' with 'x': " + s1.replace("l", "x"));
        // .substring(int n1, int n2) - gets the substring between n1 (includes) and n2
        // (doesnt include)
        System.out.println("first 4 letters: " + s1.substring(0, 4));
        System.out.println("last 4 letters: " + s1.substring(s1.length() - 4));
        // .toLowerCase() - puts it in lower case
        System.out.println("lower case: " + s1.toLowerCase());
        System.out.println("upper case: " + s1.toUpperCase());

    }
}
