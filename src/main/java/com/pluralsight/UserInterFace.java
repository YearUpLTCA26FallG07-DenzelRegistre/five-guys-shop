package com.pluralsight;

import java.lang.invoke.SwitchPoint;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterFace {

    private Order order = new Order();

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
            String confrimAnswer;
            switch (choice){
                case 1 -> showOrderscreen();
                case 0 -> {
                    confrimAnswer = promptForString("Are you Sure? (yes/no) ");
                    if (confrimAnswer.equalsIgnoreCase("yes")){
                        System.out.println("Have a Great Day! ");
                        choice = 99;
                    } else if (confrimAnswer.equalsIgnoreCase("no")){
                        System.out.println("Please enter 1 to create a order.");
                    }
                }
                default -> System.out.println("Invalid command, please try again. ");
            }
        } while (choice != 99);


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
                    } else if (confrimAnswer.equalsIgnoreCase("no")){
                        showOrderscreen();
                    }
                }


            }
        } while (choice2 != 0);
    }

    public Sandwich addSandwich(){

        int bread;
        int breadSize;
        int meatTopping;

        String breadMenu = """
                How you want your sandwich?
                1. White   |2. Wheat
                3. Rye     |4. Wraps
                """;
        String breadSizeMenu = """
                What size would you like your bread?
                1. Small    |2. Medium      |3. Large
                """;
        String meatToppingMenu = """
                Which meat would you want on your sandwich?
                1. steak       |2. ham       |3. salami
                4. roast beef  |5. chicken   |6. bacon     |7. no meat
                """;
        String extraMeatMenu = "Would you like extra meat? (yes/no) ";

        String cheeseToppingMenu = """ 
                What Cheese would you like ?
                1. american     |2. provolone   |3. cheddar
                4. swiss
                """;
        String extraCheeseMenu = "Would you like extra cheese?(yes/no) ";



        String regularToppingsMenu = """ 
                What topping would you like ?
                1. Lettuce      |2. Peppers     |3. Onions      |4. Tomatoes
                5. Jalapeños    |6. Pickles     |7. Guacamole   |8. Mushrooms |9. Done
                """;

        String saucesMenu = """ 
                What sauces would you like?
                1. Mayo     |2. Mustard     |3. Ketchup     |4. Italian
                5. Thousand island      |6. Vinaigrette     |7. Done
                """;

        bread = promptForInt(breadMenu);

        String bSelectedName = null;
        String b2SelectedName = null;
        String mSelectedName = null;
        String cSelectedName = null;


        switch (bread) {
            case 1:
                bSelectedName = "White";
                break;
            case 2:
                bSelectedName = "Wheat";
                break;
            case 3:
                bSelectedName = "Rye";
                break;
            case 4:
                bSelectedName = "Wraps";
                break;
            default:
                System.out.println("Error");
        }
        breadSize = promptForInt(breadSizeMenu);
        switch (breadSize){
            case 1:
                b2SelectedName = "Small ";
                break;
            case 2:
                b2SelectedName = "Medium ";
                break;
            case 3:
                b2SelectedName = "Large ";
                break;
            default:
                System.out.println("Error");

        }
        Sandwich sandwich = new Sandwich(bSelectedName, breadSize);

        meatTopping = promptForInt(meatToppingMenu);
        switch (meatTopping){
            case 1:
                mSelectedName = "Steak ";
                break;
            case 2:
                mSelectedName = "Ham ";
                break;
            case 3:
                mSelectedName = "Salami ";
                break;
            case 4:
                mSelectedName = "Roast beef ";
                break;
            case 5:
                mSelectedName = "Chicken ";
                break;
            case 6:
                mSelectedName = "Bacon ";
                break;
            case 7:
                break;
            default:
                System.out.println("Error");

        }

        String extraMeat = promptForString(extraMeatMenu);
         if (extraMeat.equalsIgnoreCase("yes")){
             System.out.println("extra meat added");
         } else if (extraMeat.equalsIgnoreCase("No")){

         }


        int cheeseTopping = promptForInt(cheeseToppingMenu);
         switch (cheeseTopping){
             case 1:
                 cSelectedName = "American ";
                 break;
             case 2:
                 cSelectedName = "Provolone ";
                 break;
             case 3:
                 cSelectedName = "Cheddar ";
                 break;
             case 4:
                 cSelectedName = "Swiss ";
                 break;
         }


        String extraCheese = promptForString(extraCheeseMenu);
         if (extraCheese.equalsIgnoreCase("yes")){
             System.out.println("extra cheese added ");
         } if (extraCheese.equalsIgnoreCase("no")){
            System.out.println("no extra cheese");
        }
        int topping;
        do {
            topping = promptForInt(regularToppingsMenu);
            switch (topping) {
                case 1: sandwich.addTopping("Lettuce");   break;
                case 2: sandwich.addTopping("Peppers");   break;
                case 3: sandwich.addTopping("Onions");    break;
                case 4: sandwich.addTopping("Tomatoes");  break;
                case 5: sandwich.addTopping("Jalapeños"); break;
                case 6: sandwich.addTopping("Pickles");   break;
                case 7: sandwich.addTopping("Guacamole"); break;
                case 8: sandwich.addTopping("Mushrooms"); break;
                case 9: break;   // done
                default: System.out.println("Invalid choice, try again.");
            }
        } while (topping != 9);

        int sauce;
        do {
            sauce = promptForInt(saucesMenu);
            switch (sauce) {
                case 1: sandwich.addSauce("Mayo");            break;
                case 2: sandwich.addSauce("Mustard");         break;
                case 3: sandwich.addSauce("Ketchup");         break;
                case 4: sandwich.addSauce("Italian");         break;
                case 5: sandwich.addSauce("Thousand Island"); break;
                case 6: sandwich.addSauce("Vinaigrette");     break;
                case 7: break;   // done
                default: System.out.println("Invalid choice, try again.");
            }
        } while (sauce != 7);

        return sandwich;

    }

    public Hotdog addHotdog() {

        String hotdogMeatToppingMenu = """ 
                What meat do you want?
                1. Beef     |2. Chicken
                """;
        String hotdogBreadMenu = """
                What bread you want?
                1. White    |2. Wheat
                """;

        String regularToppingsMenu = """ 
                What topping would you like ?
                1. Lettuce      |2. Peppers     |3. Onions      |4. Tomatoes
                5. Jalapeños    |6. Pickles     |7. Mushrooms   |8. Done
                """;
        String hotdogSauceMenu = """
                What sauce would you like ?
                1. Ketchup      |2. Mustard     |3. Relish
                4. Done
                """;


        // meat: keep asking until the choice is valid
        String meatName = null;
        while (meatName == null) {
            int hotdogMeat = promptForInt(hotdogMeatToppingMenu);
            switch (hotdogMeat) {
                case 1: meatName = "Beef";    break;
                case 2: meatName = "Chicken"; break;
                default: System.out.println("Invalid choice, try again.");
            }
        }

        // bread: same pattern
        String breadName = null;
        while (breadName == null) {
            int hotdogBread = promptForInt(hotdogBreadMenu);
            switch (hotdogBread) {
                case 1: breadName = "White"; break;
                case 2: breadName = "Wheat"; break;
                default: System.out.println("Invalid choice, try again.");
            }
        }
        Hotdog hotdog = new Hotdog(breadName, meatName);
        int topping;
        do {
            topping = promptForInt(regularToppingsMenu);
            switch (topping) {
                case 1 -> hotdog.addTopping("Lettuce");
                case 2 -> hotdog.addTopping("Peppers");
                case 3 -> hotdog.addTopping("Onions");
                case 4 -> hotdog.addTopping("Tomatoes");
                case 5 -> hotdog.addTopping("Jalapeños");
                case 6 -> hotdog.addTopping("Pickles");
                case 7 -> hotdog.addTopping("Mushrooms");
                case 8 -> System.out.println("Done adding toppings.");
                default -> System.out.println("Invalid choice, try again.");
            }
        } while (topping != 8);

        int sauce;
        do {
            sauce = promptForInt(hotdogSauceMenu);
            switch (sauce) {
                case 1: hotdog.addSauce("Ketchup"); break;
                case 2: hotdog.addSauce("Mustard"); break;
                case 3: hotdog.addSauce("Relish");  break;
                case 4: System.out.println("Done adding sauce."); break;

                default: System.out.println("Invalid choice, try again.");
            }
        } while (sauce != 4);


        order.add(hotdog);
        System.out.println("Hotdog has been added");

        return hotdog;

    }
    public void addDrink(){
        // number of drinks
        // create a loop where depending on how many drinks they have it make them pick each drink and size
        String drinkMenu = """
                What drink would you like?
                1. Coca cola    |2. Sprite      |3. Canada dry
                4. Fanta        |5. Dr Pepper   |6. Water
                """;
        String drinkSizeMenu = """
                What size would you like?
                1. Small        |2. Medium      |3. Large
                """;
        int drinkChoice = promptForInt(drinkMenu);
        String selectedName = null;
        String selectedName2 = null;
        int drinkSize = promptForInt(drinkSizeMenu);
        // fix drinkChoice default
        switch (drinkChoice) {
            case 1:
                selectedName = "Coca cola";
                break;
            case 2:
                selectedName = "Sprite";
                break;
            case 3:
                selectedName = "Canada dry";
                break;
            case 4:
                selectedName = "Fanta";
                break;
            case 5:
                selectedName = "Dr Pepper";
                break;
            case 6:
                selectedName = "Water";
                break;
            default:
                System.out.println("Error not in range");


        }
        switch (drinkSize){
            case 1:
                selectedName2 = "Small";
                break;
            case 2:
                selectedName2 = "Medium";
                break;
            case 3:
                selectedName2 = "Large";
                break;
            default:
                System.out.println("Error");

        }
        if (selectedName != null && selectedName2 != null){
            Drink drink = new Drink(selectedName,selectedName2);
            System.out.println(drink.getSize() + " " + drink.getName() + " has been added");
        }


    }

    public void addSides(){

        String sidesMenu = """
                1. Chips    |2. French Fries
                """;
        String chipsNameMenu = """
                1. Doritos      |2. Lays        |3. Sunchips
                """;
        String frenchFriesMenu = """
                1. regular      |2. cajun       |3.no salt
                """;
        String frenchFriesSizeMenu = """ 
                which size would you like?
                1. Small        |2. Medium      |3. Large
                """;
        int sides = promptForInt(sidesMenu);
        String fSelectedName = null;
        String f2SelectedName = null;
        if (sides == 2) {
            int frenchFries = promptForInt(frenchFriesMenu);
            switch (frenchFries) {
                case 1:
                    fSelectedName = "Regular fries ";
                    break;
                case 2:
                    fSelectedName = "Cajun fries ";
                    break;
                case 3:
                    fSelectedName = "No salt fries ";
                    break;
                default:
                    System.out.println("Error not in range");
                    break;

            }
            int frenchFriesSize = promptForInt(frenchFriesSizeMenu);
            switch (frenchFriesSize){
                case 1 :
                    f2SelectedName = "Small ";
                    break;
                case 2 :
                    f2SelectedName = "Medium ";
                    break;
                case 3 :
                    f2SelectedName = "Large ";
                    break;
                default:
                    System.out.println("error");
            }

            if (fSelectedName != null && f2SelectedName != null ){
                FrenchFries frenchFries1 = new FrenchFries(fSelectedName, f2SelectedName);
                System.out.println(frenchFries1.getSize()+ " " + frenchFries1.getName() + " has been added");
            }

        } else {
            int chipsChoice = promptForInt(chipsNameMenu);
            String selectedName = null;

            switch (chipsChoice) {
                case 1:
                    selectedName = "Doritos";
                    break;
                case 2:
                    selectedName = "Lays";
                    break;
                case 3:
                    selectedName = "Sunchips";
                    break;
                default:
                    System.out.println("Error not in range");
                    break;

            }
            if (selectedName != null ){
                Chips chips = new Chips(selectedName);
                System.out.println(chips.getName() + " has been added");
            }

        }


    }

    public void checkoutScreen(){


        System.out.println("Total prices ");
    }
}
