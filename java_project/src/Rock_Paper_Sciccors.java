/*
 * Program: Rock Paper Sciccors game Player Vs. Computer
 * Author: Adiv Goldberg
 * Date created: 2025-10-10
 * Date last edited: 2025-10-10
 */

import java.util.Scanner;

public class Rock_Paper_Sciccors {
    public static void main(String[] args) {
        // define all variables
        boolean run = true; // controls while loop
        Scanner scan = new Scanner(System.in); // for inouts
        String userHand = ""; // 1 letter string of what the user plays (r/p/s)
        int computerNum = 0; // random integer for computer that gets converted into (r/p/s)
        String computerHand = ""; // 1 letter string of what the computer plays (r/p/s)
        String userResult = ""; // the result for the user (w/l/t)
        String rockString = "Rock 🪨"; // string to display for rock (r)
        String paperString = "Paper 📄"; // string to display for paper (p)
        String scissorsString = "Scissors ✂️";// string to display for scissors (s)
        String computerString = ""; // sets one of the above variables when printing to screen
        String userString = ""; // same as previous but for user
        int round = 0; // round number (how many games have been played)
        int userScore = 0; // how many wins the user has
        int computerScore = 0; // how many wins the computer has
        int ties = 0; // how many ties
        String ANSI_RED = "\u001B[31m"; // sets string color to red
        String ANSI_GREEN = "\u001B[32m"; // sets string color to green
        String ANSI_RESET = "\u001B[0m"; // sets string color back to normal

        while (run) {
            round += 1; // increase round number

            userHand = ""; // reset users hand
            // while loop to ensure proper input (keeps looping until one of the accepted
            // input is reached)
            while (!userHand.equals("r") && !userHand.equals("p") && !userHand.equals("s") && !userHand.equals("q")) {
                // ask user for hand (or if they want to quit the game)
                System.out.print("enter your hand, (R)ock, (P)aper or (S)cissors or (q) to quit: ");
                // saves first letter of input as string in lowercase, adds space for error
                // handling
                userHand = (scan.nextLine() + " ").toLowerCase().substring(0, 1);
            }

            if (userHand.equals("q")) { // if the user quits
                run = false; // stop the loop
            } else {

                // set the user string for printing to screen
                if (userHand.equals("r")) {
                    userString = rockString;
                } else if (userHand.equals("p")) {
                    userString = paperString;
                } else {
                    userString = scissorsString;
                }

                computerNum = (int) (Math.random() * 3); // generate number for computers hand

                // set computer string for printing to screen, as well as hand (r/p/s) to
                // determine winner
                if (computerNum == 0) {
                    computerHand = "r";
                    computerString = rockString;
                } else if (computerNum == 1) {
                    computerHand = "p";
                    computerString = paperString;
                } else {
                    computerHand = "s";
                    computerString = scissorsString;
                }

                // determine who won
                if (userHand.equals(computerHand)) {
                    userResult = "t";
                } else if (userHand.equals("r") && computerHand.equals("s")
                        || userHand.equals("p") && computerHand.equals("r")
                        || userHand.equals("s") && computerHand.equals("p")) {
                    userResult = "w";
                } else {
                    userResult = "l";
                }

                // print round info
                System.out.println("**********");
                System.out.println("Round: " + round);
                System.out.println("**********");
                // state what each players hand was
                System.out.println("the user plays: " + userString);
                System.out.println("the computer plays: " + computerString);

                // print result (win/loss/tie)
                if (userResult.equals("w")) {
                    System.out.println(ANSI_GREEN + "✅ You Won the point!" + ANSI_RESET);
                    userScore += 1;
                } else if (userResult.equals("l")) {
                    System.out.println(ANSI_RED + "❌ The Computer Won the point!" + ANSI_RESET);
                    computerScore += 1;
                } else {
                    System.out.println("this round was a tie");
                    ties += 1;
                }

                // print stats (wins/losses/ties)
                System.out.println("**********");
                System.out.println("Stats:");
                System.out.println(ANSI_GREEN + "User Wins: " + userScore + ANSI_RED + ", Computer Wins: "
                        + computerScore + ANSI_RESET + ", Ties: " + ties);
                System.out.println("**********");
            }

        }
    }
}