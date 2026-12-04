package com.pluralsight;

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
            String confirmAnswer;
            switch (choice){
                case 1 -> showOrderscreen();
                case 0 -> {
                    confirmAnswer = promptForString("Are you Sure? (yes/no) ");
                    if (confirmAnswer.equalsIgnoreCase("yes")){
                        System.out.println("Have a Great Day! ");
                        choice = 99;
                    } else if (confirmAnswer.equalsIgnoreCase("no")){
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
        do {
            choice2 = promptForInt(orderScreenMenu);
            switch (choice2) {
                case 1 -> addSandwich();
                case 2 -> addHotdog();
                case 3 -> addDrink();
                case 4 -> addSides();
                case 5 -> {
                    if (checkoutScreen()) {
                        choice2 = 0;               // order finished, go back to home screen
                    }
                }
                case 0 -> {
                    String confirmAnswer = promptForString("Are you sure? (yes/no) ");
                    if (confirmAnswer.equalsIgnoreCase("yes")) {
                        order = new Order();       // throw away the order
                        System.out.println("Order cancelled.");
                    } else {
                        choice2 = -1;              // stay on this screen
                    }
                }
                default -> System.out.println("Invalid command, please try again.");
            }
        } while (choice2 != 0);
    };


    public Sandwich addSandwich(){

        int bread;
        int breadSize;
        int meatTopping;

        String breadMenu = """
                What type of bread you want?
                1. White   |2. Wheat bread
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



        String b2SelectedName = null;
        String mSelectedName = null;
        String cSelectedName = null;


        String bSelectedName = null;
        while (bSelectedName == null) {
            bread = promptForInt(breadMenu);
            switch (bread) {
                case 1: bSelectedName = "White"; break;
                case 2: bSelectedName = "Wheat"; break;
                case 3: bSelectedName = "Rye";   break;
                case 4: bSelectedName = "Wraps"; break;
                default: System.out.println("Invalid choice, try again.");
            }
        }

        breadSize = 0;
        while (breadSize < 1 || breadSize > 3) {
            breadSize = promptForInt(breadSizeMenu);
            if (breadSize < 1 || breadSize > 3) {
                System.out.println("Invalid choice, try again.");
            }
        }

        Sandwich sandwich = new Sandwich(bSelectedName, breadSize);


        meatTopping = promptForInt(meatToppingMenu);
        switch (meatTopping) {
            case 1: mSelectedName = "Steak";       break;
            case 2: mSelectedName = "Ham";         break;
            case 3: mSelectedName = "Salami";      break;
            case 4: mSelectedName = "Roast beef";  break;
            case 5: mSelectedName = "Chicken";     break;
            case 6: mSelectedName = "Bacon";       break;
            case 7: break;   // no meat
            default: System.out.println("Error");
        }
        if (mSelectedName != null) {
            boolean extraMeat = promptForString(extraMeatMenu).equalsIgnoreCase("yes");
            sandwich.setMeat(new Meat(mSelectedName, extraMeat));
        }

        int cheeseTopping = promptForInt(cheeseToppingMenu);
        switch (cheeseTopping) {
            case 1: cSelectedName = "American";  break;
            case 2: cSelectedName = "Provolone"; break;
            case 3: cSelectedName = "Cheddar";   break;
            case 4: cSelectedName = "Swiss";     break;
            default: System.out.println("Error");
        }

        if (cSelectedName != null) {
            boolean extraCheese = promptForString(extraCheeseMenu).equalsIgnoreCase("yes");
            sandwich.setCheese(new Cheese(cSelectedName, extraCheese));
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

        order.add(sandwich);
        System.out.println("Sandwich has been added");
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

        // bread: keep asking until the choice is valid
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

        String drinkMenu = """
                What drink would you like?
                1. Coca cola    |2. Sprite      |3. Canada dry
                4. Fanta        |5. Dr Pepper   |6. Water
                """;
        String drinkSizeMenu = """
                What size would you like?
                1. Small        |2. Medium      |3. Large
                """;
        // drink: keep asking until valid
        String drinkName = null;
        while (drinkName == null) {
            int drinkChoice = promptForInt(drinkMenu);
            switch (drinkChoice) {
                case 1: drinkName = "Coca cola";  break;
                case 2: drinkName = "Sprite";     break;
                case 3: drinkName = "Canada dry"; break;
                case 4: drinkName = "Fanta";      break;
                case 5: drinkName = "Dr Pepper";  break;
                case 6: drinkName = "Water";      break;
                default: System.out.println("Invalid choice, try again.");
            }
        }

        // size: keep asking until valid
        String sizeName = null;
        while (sizeName == null) {
            int drinkSize = promptForInt(drinkSizeMenu);
            switch (drinkSize) {
                case 1: sizeName = "Small";  break;
                case 2: sizeName = "Medium"; break;
                case 3: sizeName = "Large";  break;
                default: System.out.println("Invalid choice, try again.");
            }
        }

        Drink drink = new Drink(drinkName, sizeName);
        order.add(drink);
        System.out.println(drink.getSize() + " " + drink.getName() + " has been added");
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

            if (fSelectedName != null && f2SelectedName != null) {
                FrenchFries frenchFries1 = new FrenchFries(fSelectedName, f2SelectedName);
                order.add(frenchFries1);
                System.out.println(frenchFries1.getSize() + " " + frenchFries1.getName() + " has been added");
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
            if (selectedName != null) {
                Chips chips = new Chips(selectedName);
                order.add(chips);
                System.out.println(chips.getName() + " has been added");
            }

        }


    }

    public boolean checkoutScreen() {
        if (order.isEmpty()) {
            System.out.println("Your order is empty. Add something first.");
            return false;
        }

        Receipt receipt = new Receipt(order);
        System.out.println(receipt.buildText());

        String confirm = promptForString("Confirm order? (yes/no) ");
        if (confirm.equalsIgnoreCase("yes")) {
            receipt.saveCsv();
            order = new Order();
            return true;
        }

        System.out.println("Order not confirmed. Going back.");
        return false;
    }


}
