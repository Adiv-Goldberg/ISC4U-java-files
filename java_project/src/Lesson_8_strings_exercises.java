import java.util.Scanner;

public class Lesson_8_strings_exercises {
    public static void main(String[] args) {
        // 1
        Scanner scan = new Scanner(System.in);

        System.out.println("enter a 2 word string using proper casing: ");
        String s1 = scan.nextLine();

        // a
        System.out.println("string length = " + s1.length());
        // b
        System.out.println("the 3rd letter is " + s1.charAt(2));
        // c
        System.out.println(
                "the first letter is " + s1.charAt(0) + " and the last letter is " + s1.charAt(s1.length() - 1));
        // d
        System.out.println("wihtou last and first letter: " + s1.substring(1, s1.length() - 1));
        // e
        System.out.println("first 3 letters" + s1.substring(0, 3));
        // f
        System.out.println("last 3 letters" + s1.substring(s1.length() - 3));
        // g
        System.out.println("in lowercase: " + s1.toLowerCase());
        // h
        System.out.println("in uppercase: " + s1.toUpperCase());
        // i
        System.out.println("name a letter in the string: ");
        String c1 = scan.nextLine();

        System.out.println("the letter " + c1 + " is at location " + s1.indexOf(c1));
        // j
        int spaceIndex = s1.indexOf(" ");
        System.out.println("space is at location " + spaceIndex);
        // k
        String word1 = s1.substring(0, spaceIndex);
        String word2 = s1.substring(spaceIndex + 1);

        System.out.println("word 1 is " + word1 + " word 2 is " + word2);
        // l
        String sNoVowels = s1.replace("a", "*");
        sNoVowels = sNoVowels.replace("e", "*");
        sNoVowels = sNoVowels.replace("i", "*");
        sNoVowels = sNoVowels.replace("o", "*");
        sNoVowels = sNoVowels.replace("u", "*");
        sNoVowels = sNoVowels.replace("A", "*");
        sNoVowels = sNoVowels.replace("E", "*");
        sNoVowels = sNoVowels.replace("I", "*");
        sNoVowels = sNoVowels.replace("O", "*");
        sNoVowels = sNoVowels.replace("U", "*");

        System.out.println("word without vowels is " + sNoVowels);

        // 2
        scan = new Scanner(System.in);

        System.out.println("enter the length and width of a rectangle seperated by a space (12.3 15.7): ");
        String sides = scan.nextLine();

        int sideSpaceIndex = sides.indexOf(" ");

        String w_str = sides.substring(0, sideSpaceIndex);
        String h_str = sides.substring(sideSpaceIndex + 1);

        double width = Double.parseDouble(w_str);
        double height = Double.parseDouble(h_str);

        double area = width * height;
        double perimeter = 2 * (width + height);

        System.out.println("a rectangle with a width of " + width + " and a height of " + height
                + " has a perimeter of " + perimeter + " and an area of " + area);

        // 3
        scan = new Scanner(System.in);

        System.out.println("input sides A and B of a triangle seperated by a space: ");
        String tri = scan.nextLine();

        int triSpaceIndex = tri.indexOf(" ");

        String a_str = tri.substring(0, triSpaceIndex);
        String b_str = tri.substring(triSpaceIndex + 1);

        double a = Double.parseDouble(a_str);
        double b = Double.parseDouble(b_str);

        double c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
        System.out.println("a triangle with side A = " + a + " and side B = " + b
                + " has a hypotnuse of " + c);

        // 4
        scan = new Scanner(System.in);

        System.out.println("enter a 9 digit integer: ");
        String intStr = scan.nextLine();

        // a
        String first3 = intStr.substring(0, 3);
        String second3 = intStr.substring(3, 6);
        String last3 = intStr.substring(6);

        // b
        String firstLast = first3 + last3;
        System.out.println("the first and last 3 digits together is " + firstLast);

        // c
        int num1 = Integer.parseInt(first3);
        int num2 = Integer.parseInt(second3);
        int num3 = Integer.parseInt(last3);

        int sum = num1 + num2 + num3;

        System.out.println("the sum of the groups of 3 digits is " + sum);
    }
}
