/*
 * Program: Cashier simulator
 * Author: Adiv Goldberg
 * Date created: 2025-09-16
 * Date last edited: 2025-09-17
 */

import java.util.Scanner;

public class Cashier_assignment {
    public static void main(String[] args) {

        // intro to program
        System.out.println(
                "welcome to the cashier simulator, here you will enter 3 items and some info about them, the program will then tell you about the costs: ");

        // start scanner
        Scanner scan = new Scanner(System.in);

        // recieve input about items
        System.out.println("enter the 1st item: ");
        String item1 = scan.nextLine();

        System.out.println("enter the weight of the 1st item (lbs): ");
        String weight1Str = scan.nextLine();

        System.out.println("enter the price per pound for item 1: ");
        String price1Str = scan.nextLine();

        System.out.println("enter the 2nd item: ");
        String item2 = scan.nextLine();

        System.out.println("enter the weight of the 2nd item (lbs): ");
        String weight2Str = scan.nextLine();

        System.out.println("enter the price per pound for item 2: ");
        String price2Str = scan.nextLine();

        System.out.println("enter the 3rd item: ");
        String item3 = scan.nextLine();

        System.out.println("enter the weight of the 3rd item (lbs): ");
        String weight3Str = scan.nextLine();

        System.out.println("enter the price per pound for item 3: ");
        String price3Str = scan.nextLine();

        scan.close();

        // convert weight and price to doubles
        Double weight1 = Double.parseDouble(weight1Str);
        Double weight2 = Double.parseDouble(weight2Str);
        Double weight3 = Double.parseDouble(weight3Str);
        Double price1 = Double.parseDouble(price1Str);
        Double price2 = Double.parseDouble(price2Str);
        Double price3 = Double.parseDouble(price3Str);

        // calculate info about items
        double subtotal1 = weight1 * price1;
        double subtotal2 = weight2 * price2;
        double subtotal3 = weight3 * price3;

        double sumPrice = subtotal1 + subtotal2 + subtotal3;
        double Tax = 0.13;
        double taxPrice = sumPrice * Tax;
        double finalPrice = sumPrice + taxPrice;

        // output info about items
        String item1_output = "item 1: " + item1 + ", weight: " + String.format("%.1f", weight1) + " lbs, price: $"
                + String.format("%.2f", price1) + "/lb, Subtotal: $" + String.format("%.2f", subtotal1);
        System.out.println(item1_output);

        String item2_output = "item 2: " + item2 + ", weight: " + String.format("%.1f", weight2) + " lbs, price: $"
                + String.format("%.2f", price2) + "/lb, Subtotal: $" + String.format("%.2f", subtotal2);
        System.out.println(item2_output);

        String item3_output = "item 3: " + item3 + ", weight: " + String.format("%.1f", weight3) + " lbs, price: $"
                + String.format("%.2f", price3) + "/lb, Subtotal: $" + String.format("%.2f", subtotal3);
        System.out.println(item3_output);

        System.out.println("the subtotal is: $" + String.format("%.2f", sumPrice));

        System.out.println("with " + String.format("%.1f", Tax * 100) + "% tax, you pay $"
                + String.format("%.2f", taxPrice) + " in tax");

        System.out.println("in total you pay: $" + String.format("%.2f", finalPrice));

    }
}
