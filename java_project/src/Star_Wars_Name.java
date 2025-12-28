/*
 * Program: star wars name generator
 * Author: Adiv Goldberg
 * Date created: 2025-12-16
 * Date last edited: 2025-12-16
 */

import java.util.Scanner;

public class Star_Wars_Name {

    private static String nameGenerator(String firstName, String lastName) {
        // list of star wars names [first, last]
        String[][] Names = new String[][] {
                { "Luke", "Skywalker" },
                { "Leia", "Organa" },
                { "Han", "Solo" },
                { "Obi-Wan", "Kenobi" },
                { "Yoda", "Jedi" },
                { "Chewbacca", "Wookiee" },
                { "Darth", "Vader" },
                { "Anakin", "Tano" },
                { "Ahsoka", "Fett" },
                { "Boba", "Palpatine" }
        };

        // iterate through letters in first name and add the number values
        int fNameSum = 0;
        String fLower = firstName.toLowerCase();
        for (int i = 0; i < firstName.length(); i++) {
            fNameSum += fLower.charAt(i);
        }

        // iterate through letters in last name and add the number values
        int lNameSum = 0;
        String lLower = lastName.toLowerCase();
        for (int i = 0; i < lastName.length(); i++) {
            lNameSum += lLower.charAt(i);
        }

        // use modulus to ensure name is between 0-9
        int fNameIndex = fNameSum % Names.length;
        int lNameIndex = lNameSum % Names.length;

        // find name in 2d array
        String sWarsName = Names[fNameIndex][0] + " " + Names[lNameIndex][1];

        // write message
        String sWarsMessage = "May the force be with you, master " + sWarsName;

        return sWarsMessage;

    }

    public static void main(String[] args) {
        // welcome message
        System.out.println("Welcome to the Star Wars name generator!");

        Scanner scan = new Scanner(System.in);

        // ask for first and last name
        System.out.print("Enter your first name: ");
        String fName = scan.nextLine();

        System.out.print("Enter your last name: ");
        String lName = scan.nextLine();

        // call name generator method
        String StarWarsName = nameGenerator(fName, lName);

        // output name
        System.out.println(StarWarsName);
    }
}
