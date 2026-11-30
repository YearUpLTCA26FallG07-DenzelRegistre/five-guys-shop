package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInterFace {


    private static final Scanner scanner = new Scanner(System.in);

    public static String promptForString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public static int promptForInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    public static double promptForDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    public void showHomescreen(){

        String homeScreenMenuText = """ 
                Hi Welcome to Five Guys !! What would you like to do?
                1. - New Order
                0. - Exit
                """;


        int choice;

        do {
            choice = promptForInt(homeScreenMenuText);

            switch (choice){
                case 0 -> System.out.println("Have a Greet day!!");
                case 1 -> showOrderscreen();
                default -> System.out.println("Invalid command, please try again. ");
            }
        } while (choice != 0);


    }

    public void showOrderscreen(){
        String orderScreenMenu = """
                What would you like ?
                1. Add Sandwich |2. Add Hotdog
                3. Add a Drink  |4. Add Sides
                5. Checkout     |0. Cancel Order
                """;
        int choice2;
        String confrimAnswer;
        do {

            choice2 = promptForInt(orderScreenMenu);
            switch (choice2){
                case 1 -> addSandwich();
                case 2 -> addHotdog();
                case 3 -> addDrink();
                case 4 -> addSides();
                case 5 -> checkoutScreen();
                case 0 -> {
                    confrimAnswer = promptForString("Are you Sure? (yes/no) ");
                    if (confrimAnswer.equalsIgnoreCase("yes")){
                        break;
                    } else {
                        showOrderscreen();
                    }
                }


            }
        } while (choice2 != 0);
    }

    public void addSandwich(){
        int bread;
        int breadSize;
        String meatTopping;

        String breadMenu = """
                How you want your sandwich?
                1. White   |2. Wheat
                3. Rye     |4. Wraps
                """;
        String breadSizeMenu = """
                1. Small    |2. Medium
                3. Large
                """;
        String meatToppingMenu = """
                Which meat would you want on your sandwich?
                steak       | ham       | salami
                roast beef  | chicken   | bacon
                """;

        bread = promptForInt(breadMenu);
        breadSize = promptForInt(breadSizeMenu);
        meatTopping = promptForString(meatToppingMenu);

        if (meatTopping.equalsIgnoreCase("steak")
                || meatTopping.equalsIgnoreCase("ham")
                || meatTopping.equalsIgnoreCase("salami")
                || meatTopping.equalsIgnoreCase("roast beef")
                || meatTopping.equalsIgnoreCase("chicken")
                || meatTopping.equalsIgnoreCase("bacon")){

        }
        else while ( meatTopping.equalsIgnoreCase("steak")){
            meatTopping = promptForString(meatToppingMenu);

        }


    }

    public void addHotdog(){
        System.out.println("Hotdog");
    }
    public void addDrink(){
        System.out.println("Drink");
    }

    public void addSides(){
        System.out.println("French Fries");
    }

    public void checkoutScreen(){
        System.out.println("Total prices ");
    }
}
