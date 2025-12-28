/*
 * Program: slot machine
 * Author: Adiv Goldberg
 * Date created: 2025-11-04
 * Date last edited: 2025-11-13
 */

import java.util.Scanner;

public class loops_assignment {
    public static void main(String[] args) {
        // slot
        String[] slotOpts = new String[] { "@", "$", "!", "X", "A", "*" };
        double[] multipliers = new double[] { 6, 5.5, 5, 4, 2.5, 1.5 }; // how much each is worth, index matches index
        String[] curSlot = new String[9];
        double[] curMults = new double[9];

        int ROUNDS = 20;
        int roundsPlayed = 0;
        Double[] roundWinnings = new Double[ROUNDS];

        // budget
        double initialBudget = 100;
        double budget = initialBudget;
        double maxBudget = budget;

        // welcome message and rules
        System.out.println("Welcome to the Slot Machine!");
        System.out.println("*************************************************");

        // Budget Information
        System.out.println("Starting Budget: $" + String.format("%.2f", budget));
        System.out.println("Goal: Spin the 3x3 slot grid by placing a bet and match symbols to win!");
        String minusString = "";

        // Output Slot Symbols and Multipliers
        System.out.println("-------------------------------------------------");
        System.out.println("winnings multiply your bet by a certain amount:");
        System.out.println("Symbol | Multiplier");
        System.out.println("-------------------------------------------------");
        System.out.println("  " + slotOpts[0] + "    | x" + String.format("%.1f", multipliers[0]));
        System.out.println("  " + slotOpts[1] + "    | x" + String.format("%.1f", multipliers[1]));
        System.out.println("  " + slotOpts[2] + "    | x" + String.format("%.1f", multipliers[2]));
        System.out.println("  " + slotOpts[3] + "    | x" + String.format("%.1f", multipliers[3]));
        System.out.println("  " + slotOpts[4] + "    | x" + String.format("%.1f", multipliers[4]));
        System.out.println("  " + slotOpts[5] + "    | x" + String.format("%.1f", multipliers[5]));
        System.out.println("-------------------------------------------------");
        System.out.println();

        // Rules of the Game
        System.out.println("GAME RULES:");
        System.out.println(
                "1. Enter an amount to bet from your budget. (must be more than 0, and not more than your budget)");
        System.out.println("2. The 3x3 grid will spin and show 9 symbols.");
        System.out.println(
                "3. You win if you get three of the same symbol in a row (horizontally, vertically, diagonally):");
        System.out.println(
                "    - you can win multiple times on the same bet, each win multiplies your initial bet by its multiplier and adds it to your winnings");
        System.out.println(
                "4. If ALL 9 symbols on the entire board are the same, your total winnings for that spin are multiplied by an additional 5");
        System.out.println(
                "5. the game ends if your budget hits $0, if the user quits (by entering a negative bet), or if the game goes "
                        + ROUNDS + " rounds");
        System.out.println("Good luck!");

        // open scanner
        Scanner scan = new Scanner(System.in);

        // game loop
        for (int round = 0; round < ROUNDS; round++) {

            System.out.println("*************************************************");

            // end game if user runs out of money
            if (budget < 0.01) {
                System.out.println("You are out of money. Game over.");

                scan = new Scanner(System.in);
                System.out.print("hit enter to see final results: ");
                scan.nextLine();
                break;
            }

            System.out.println("round: " + (round + 1));

            // user input for their bet
            double bet = 0;
            while (bet == 0 || bet > budget) {
                System.out.print("you have $" + String.format("%.2f", budget)
                        + " left enter how much you want to bet or (-1) to quit: $");
                bet = scan.nextDouble();
            }
            System.out.println();

            // quit if bet is less than 0, otherwise run the game
            if (bet < 0) {
                break;
            } else {
                // create slot
                for (int i = 0; i < 9; i++) {
                    int randSlotNum = (int) (Math.random() * 6);
                    curSlot[i] = slotOpts[randSlotNum];
                    curMults[i] = multipliers[randSlotNum];
                }

                // print slot
                for (int i = 0; i < curSlot.length; i++) {
                    System.out.print(curSlot[i] + " ");
                    if ((i + 1) % 3 == 0) {
                        System.out.println();
                    }
                }

                System.out.println();

                // set winning and remove bet from budget
                double winnings = 0;
                budget -= bet;

                // check for 3 in a row (horizontal)
                for (int i = 0; i < 9; i += 3) {
                    if (curSlot[i].equals(curSlot[i + 1]) && curSlot[i].equals(curSlot[i + 2])) {
                        winnings += bet * curMults[i];
                        System.out.println("you got 3 " + curSlot[i] + "'s in a row (horizontally)");
                    }
                }

                // check for 3 in a row (vertical)
                for (int i = 0; i < 3; i++) {
                    if (curSlot[i].equals(curSlot[i + 3]) && curSlot[i].equals(curSlot[i + 6])) {
                        winnings += bet * curMults[i];
                        System.out.println("you got 3 " + curSlot[i] + "'s in a row (vertically)");
                    }
                }

                // check for 3 in a row diagonal
                for (int i = 0; i < 3; i += 2) {
                    if (curSlot[i].equals(curSlot[4]) && curSlot[i].equals(curSlot[8 - i])) {
                        winnings += bet * curMults[i];
                        System.out.println("you got 3 " + curSlot[i] + "'s in a row (diagonally)");
                    }
                }

                // check if the whole board is identical and apply winnings

                boolean isClear = true;
                for (int i = 0; i < 9; i++) {
                    if (i > 0) {
                        if (!(curSlot[i].equals(curSlot[0]))) {
                            isClear = false;
                            break;
                        }
                    }
                }

                if (isClear) {
                    System.out.println("You cleared the board! ");
                    winnings *= 5;
                }

                // if they, add a minus sign (or dont) to the print statement, adjust budget too
                if (winnings == 0) {
                    System.out.println("you lost the bet.");
                    minusString = "-";
                } else {
                    budget += winnings;
                    minusString = "";
                }

                // print info to screen about winnings
                double profit = winnings - bet;
                System.out.println(
                        "you bet $" + String.format("%.2f", bet) + " to win $" + String.format("%.2f", winnings)
                                + " for a profit of " + minusString + "$"
                                + String.format("%.2f", Math.abs(profit)));

                roundWinnings[round] = winnings;

                // find max money the user has/had
                if (budget > maxBudget) {
                    maxBudget = budget;
                }

                roundsPlayed = round + 1;

                // tell user its the last round
                if (round == ROUNDS - 1) {
                    System.out.println("*************************************************");
                    System.out.println("game over. 0 more rounds remaining.");

                    scan = new Scanner(System.in);
                    System.out.print("hit enter to see final results: ");
                    scan.nextLine();
                }

            }

        }

        // print final game stats
        System.out.println("*************************************************");

        for (int i = 0; i < roundsPlayed; i++) {
            System.out.println("round " + (i + 1) + ": winnings $" + String.format("%.2f", roundWinnings[i]));
        }

        System.out.println("initial budget: $" + String.format("%.2f", initialBudget));
        System.out.println("final budget: $" + String.format("%.2f", budget));
        System.out.println("the most money you had at any point was $" + String.format("%.2f", maxBudget));
        System.out.println("thanks for playing!");

    }

}
