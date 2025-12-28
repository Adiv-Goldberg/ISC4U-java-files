import java.util.Scanner;

public class Lesson_15_for_loops_problem_solving {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("enter a word: ");
        String word = scan.nextLine();

        int maxCharNum = 0;
        char maxChar = 'a';

        int netDiff = 0;
        int diff = 0;
        int maxDiff = 0;
        String diffString = "";

        int minCharNum = 300;
        char minChar = 'z';

        int maxSub = 0;
        int curSub = 1;
        int maxSubStart = 0;

        // a/b/c/d
        for (int i = 0; i < word.length(); i += 1) {
            char charAtI = word.charAt(i);
            int intAtI = charAtI;

            if (i > 0 && i < word.length()) {
                char prevChar = word.charAt(i - 1);
                int prevInt = prevChar;
                netDiff = intAtI - prevInt;
                diff = Math.abs(netDiff);

                if (diff > maxDiff) {
                    maxDiff = diff;

                    diffString = "the largest difference is: | between " + prevChar + " and " + charAtI
                            + " with a difference of " + diff + " | ";
                } else if (diff == maxDiff) {
                    diffString += "between " + prevChar + " and " + charAtI
                            + " with a difference of " + diff + " | ";
                }

                if (netDiff > 0) {
                    curSub += 1;
                } else {
                    curSub = 1;
                }

                if (curSub > maxSub) {
                    maxSub = curSub;
                    maxSubStart = i - curSub + 1;
                }

            }

            if (intAtI > maxCharNum) {
                maxCharNum = intAtI;
                maxChar = charAtI;
            }
            if (intAtI < minCharNum) {
                minCharNum = intAtI;
                minChar = charAtI;
            }

            System.out.print(charAtI + " " + intAtI + " | ");
        }
        System.out.println();
        System.out.println("the highest character is:" + maxChar);
        System.out.println("the lowest character is:" + minChar);
        System.out.println(diffString);
        System.out.println("the longest increasing substring is: " + word.substring(maxSubStart, maxSubStart + maxSub));

        String changeword = word;
        String sortWord = "";
        int maxCharind = 0;
        maxCharNum = 0;

        for (int i = 0; i < word.length(); i += 1) {
            for (int j = 0; j < changeword.length(); j += 1) {
                char charAtI = changeword.charAt(j);
                int intAtI = charAtI;

                if (intAtI > maxCharNum) {
                    maxCharNum = intAtI;
                    maxCharind = j;
                }
            }
            sortWord += changeword.charAt(maxCharind);
            changeword = changeword.substring(0, maxCharind) + changeword.substring(maxCharind + 1);
            maxCharNum = 0;

        }
        System.out.println("the worded sorted from highest to lowest char number: " + sortWord);

    }

}
