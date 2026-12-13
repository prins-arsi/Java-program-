package com.mycompany.restaurantsystem;
import java.util.Scanner;
public class RestaurantSystem {

    public static void main(String[] args) {
        
  Scanner scann = new Scanner (System.in);
         
         //data
        final int TABLES = 5;
        final int MAX_ATTEMPTS = 3;
        final String[] STATUS_NAME = {"PENDING", "PREPARING", "READY", "DELIVERED"};

        // Menu: parallel arrays (same position = same item)
        String[] name = {"Salmon Nigiri", "Tuna Nigiri", "Uni Nigiri", "California Maki", "Spicy Tuna Roll",
                "Salmon Sashimi", "Tuna Sashimi", "Miso Soup", "Edamame", "Green Tea", "Mochi Ice Cream"};
        String[] category = {"Nigiri", "Nigiri", "Nigiri", "Maki", "Maki",
                "Sashimi", "Sashimi", "Sides and Drinks", "Sides and Drinks", "Sides and Drinks", "Dessert"};
        double[] price = {120, 130, 220, 180, 200, 250, 280, 60, 90, 50, 110};
        int[] kcal = {120, 110, 90, 190, 210, 140, 130, 40, 120, 0, 150};
        int[] protein = {8, 9, 7, 6, 9, 22, 26, 3, 11, 0, 2};
        int[] carbs = {15, 15, 10, 28, 30, 0, 0, 4, 9, 0, 28};
        int[] fat = {3, 1, 3, 6, 8, 7, 2, 1, 5, 0, 4};
        String[] allergen = {"fish", "fish", "shellfish", "crab, sesame", "fish, sesame",
                "fish", "fish", "soy", "soy", "none", "milk, soy"};
        boolean[] available = {true, true, false, true, true, true, true, true, true, true, true};
        int items = name.length;

        
        boolean[] occupied = new boolean[TABLES + 1];
        int[][] qty = new int[TABLES + 1][items];      
        int[][] status = new int[TABLES + 1][items];   
        for (int t = 0; t <= TABLES; t++) {
            for (int i = 0; i < items; i++) {
                status[t][i] = -1;
            }
        }
         
         String[] staffUser = {"admin", "chef", "waiter"};
         String[] staffPass = {"admin123", "chef123", "waiter123"};
         
         //main loop
          boolean running = true;
       while (running){
           
           
           System.out.println("\n===== RESTAURANTOS =====");
           System.out.println("[1] Customer Interface");
           System.out.println("[2] Staff Interface");
           System.out.println("[0] Exit");
           
           
           int MainChoice = -1;
           while (MainChoice < 0 || MainChoice > 2 ){
           System.out.print("Choice: ");
               try {
                   MainChoice = Integer.parseInt(scann.nextLine().trim());
               } catch (NumberFormatException e) {
                   MainChoice = -1;
               }
           
            if (MainChoice < 0 || MainChoice > 2) {
                    System.out.println("Enter a number from 0 to 2.");
                    
             }
           
           }
           
           switch (MainChoice) {
               //Customer
               case 1:{
               int table =  0;
               
                   System.out.println("\n===== RESTAURANTOS =====");
                   System.out.println("[1] Select table  [2] Resume my table  [0] Back");
                   int Choice = -1;
                   while (Choice < 0 || Choice > 2 ){
                   System.out.print("Choice: ");
                        try {
                   Choice = Integer.parseInt(scann.nextLine().trim());
               } catch (NumberFormatException e) {
                   Choice = -1;
               }
           
            if (Choice < 0 || Choice > 2) {
                    System.out.println("Enter a number from 0 to 2.");
                    
                     }
                   }
                   
                   //New table
                 if (Choice == 1) {
                        System.out.print("Free tables: ");
                        boolean anyFree = false;
                        for (int t = 1; t <= TABLES; t++) {
                            if (!occupied[t]) {
                                System.out.print(t + " ");
                                anyFree = true;
                            }
                        }
                        System.out.println();

                        if (!anyFree) {
                            System.out.println("None free. Please wait.");
                        } else {
                            int pick = -1;
                            while (pick < 1 || pick > TABLES) {
                                System.out.print("Select table (1-" + TABLES + "): ");
                                try {
                                    pick = Integer.parseInt(scann.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    pick = -1;
                                }
                                if (pick < 1 || pick > TABLES) {
                                    System.out.println("Enter a number from 1 to " + TABLES + ".");
                                }
                            }
                            if (occupied[pick]) {
                                System.out.println("Table " + pick + " is occupied.");
                            } else {
                                occupied[pick] = true;
                                table = pick;
                                System.out.println("Table " + pick + " assigned.");
                            }
                        }       
                    }
                 
                 //resume table
                 if (Choice == 2){
                 int pick = -1;
                 while (pick < 1 || pick > TABLES){
                     System.out.print("Your table number (1-"+ TABLES +"): ");
                     try {
                         pick = Integer.parseInt(scann.nextLine().trim());
                     } catch (NumberFormatException e){
                     pick = -1;
                     }
                     if (pick < 1 || pick > TABLES){
                         System.out.println("Enter a number from 1 to "+ TABLES + ".");
                     }
                 
                 }
                 if (!occupied[pick]) {
                            System.out.println("Table " + pick + " has no active session.");
                        } else {
                            table = pick;
                        }
                     
                 }
                 //  menu if tables is chosen 
                 boolean inMenu = table != 0;
                   while (inMenu) { 
                       System.out.println("\n===== RESTAURANTOS =====");
                       System.out.println("------- Table"+ table + " -------");
                       System.out.println("[1] View Menu  [2] Add Order");
                       System.out.println("[3] My Orders  [4] Update Quantity");
                       System.out.println("[5] Cancel Item  [6] Order Status");
                       System.out.println("[7] Bill and Payment  [0] Back");
                       
                       int CustChoice = -1;
                       while (CustChoice < 0 || CustChoice > 7){
                           System.out.print("Choice: ");
                            try {
                   CustChoice = Integer.parseInt(scann.nextLine().trim());
               } catch (NumberFormatException e) {
                   CustChoice = -1;
               }
           
            if (CustChoice < 0 || CustChoice > 7) {
                    System.out.println("Enter a number from 0 to 7.");
                    
                         }
                       }
                       
                 switch (CustChoice) {
                     // view menu
                     case 1: {
                         String lastCategory = "";
                                for (int i = 0; i < items; i++) {
                                    if (!category[i].equals(lastCategory)) {
                                        System.out.println("\n-- " + category[i].toUpperCase() + " --");
                                        lastCategory = category[i];
                                    }
                                    System.out.printf("#%-2d %-16s P%-6.2f %s%n", i + 1, name[i], price[i],
                                            available[i] ? "[Available]" : "[UNAVAILABLE]");
                                    System.out.printf("    %d kcal | P %dg C %dg F %dg | Allergens: %s%n",
                                            kcal[i], protein[i], carbs[i], fat[i], allergen[i]);
                                }
                                break;
                     
                         }
                      //add order
                     case 2: {
                        int item = -1;
                        while (item != 0) {
                            item = -1;
                            while (item < 0 || item > items){
                                System.out.print("Item # (0 to stop): ");
                                try {
                                item = Integer.parseInt(scann.nextLine().trim());
                                } catch (NumberFormatException e) {
                                item = -1;
                                }
                             if (item < 0 || item > items){
                                 System.out.println("Enter a number from 0 to "+ items + ".");
                             }
                           }
                          if (item != 0) {
                          int i = item -1;
                          if (!available[i]){
                              System.out.println(name[i]+" is unavailabel.");                         
                            } else if (status[table][i] > 0){
                              System.out.println(name[i] + " is already being prepared");
                            } else {
                            int amount = -1;
                            while (amount < 1 || amount > 20){
                                System.out.print("Quantity (1-20): ");
                                try {
                                amount = Integer.parseInt(scann.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    amount = -1;
                                }
                                if (amount < 1 || amount > 20){
                                    System.out.println("Enter a number from 1-20.");
                                }
                             }
                            qty[table][i] += amount;
                            status[table][i] = 0;
                            System.out.println("Added " + amount + " x " + name[i] + " (PENDING).");
                            
                            }
                          
                          }  
                        
                        }
                        break;                     
                     }
                     //my orders and order status
                     case 3:
                     case 6:{
                     boolean anyOrder = false;
                         System.out.println("\nYour Orders: ");
                         for (int i = 0; i < items; i++){
                             if (status[table][i] >= 0){
                                 System.out.printf("#%-2d %-16s x%-2d %-10s P%.2f%n", i + 1, name[i],
                                         qty[table][i], STATUS_NAME[status[table][i]],
                                         qty[table][i]*price[i]);
                                anyOrder = true;
                                
                             }
                             
                         }
                         if (!anyOrder){
                                 System.out.println("No Orders Yet.");
                             }
                     break;
                     }     
                     //update quantity
                     case 4:{
                     int item = -1;
                     while (item < 1 || item > items) {                             
                           System.out.println("Item # to Update: ");
                           try {
                             item = Integer.parseInt(scann.nextLine().trim());
                         } catch (NumberFormatException e) {
                             item = -1;
                             }
                           if (item < 1 || item > items) {
                               System.out.println("Enter a number from 1 to "+ items + ".");
                             }
                         }
                     int i = item -1;
                     if (status[table][i] < 0) {
                             System.out.println("You have not ordered this item.");
                         } else if (status[table][i] != 0) {
                             System.out.println("Cannot edit, preperation has started.");
                         } else {
                             int amount = -1;
                             while (amount < 0 || amount > 20){
                                 System.out.println("New Quantity (1-20: ");
                                 try {
                                     amount = Integer.parseInt(scann.nextLine().trim());
                                 } catch (NumberFormatException e) {
                                     amount = -1;
                                 } if (amount < 1 || amount > 20){
                                 System.out.println("Enter a number from 1 to 20.");
                                 }
                             }
                             qty[table][i] = amount;
                             System.out.println("Updated.");
                                     
                           }
                     break;
                             
                         }
                     //cancel item
                     case 5: { 
                     int item = -1;
                         while (item < 1 || item > items) {                             
                             System.out.println("Item # to cancel: ");
                             try {
                                 item = Integer.parseInt(scann.nextLine().trim());
                             } catch (NumberFormatException e) {
                                 item = -1;
                             } if (item < 0 || item > items) {
                                 System.out.println("Enter a number from 1 to "+ items + ".");
                             }
                         }
                         int i = item -1;
                         if (status[table][i] < 0) {
                             System.out.println("You have not ordered that item.");
                         } else if (status[table][i] != 0) {
                             System.out.println("Cannot cancel. Preperation has already started.");
                         } else {
                             qty[table][i] = 0;
                             status[table][i] = -1;
                             System.out.println("Canceled.");
                         }             
                            break;
                       }
                     //bill and payment
                     case 7: { 
                     int plates = 0;
                     for (int i = 0; i < items; i++ ){
                         if(status[table][i] == 3){
                             plates += qty[table][i];
                         }                       
                        }                    
                     if (plates == 0){
                         System.out.println("No delivered plates yet, so there is nothing to bill.");
                        }else {
                         double subtotal = 0;
                         int totalKcal = 0, totalProtein = 0, totalCarbs = 0, totalFat = 0;
                         boolean unfinished = false;
                         System.out.println("\n========== BILL: TABLE "+table+" ==========");
                         for (int i = 0; i < items; i++){
                             if (status[table][i] == 3){
                                 double cost = qty[table][i] * price[i];
                                 System.out.printf("%-16s %2d x %-7.2f = %9.2f%n",
                                                    name[i], qty[table][i], price[i], cost);
                                 subtotal += cost;
                                 totalKcal += qty[table][i] * kcal[i];
                                 totalProtein += qty[table][i] * protein[i];
                                 totalCarbs += qty[table][i] * carbs[i];
                                 totalFat += qty[table][i] * fat[i];
                             } else if (status[table][i] >= 0){
                                 unfinished = true;
                             }
                           }
                         //discount
                        double discount = 0;
                         if (subtotal > 800){
                             discount = subtotal * 0.10;
                         }
                         double service = (subtotal - discount) * 0.05;
                         double total = subtotal - discount + service;
                         
                         System.out.printf("Subtotal:        %9.2f%n", subtotal);
                         System.out.printf("Discount (10%%):  -%8.2f%n", discount);
                         System.out.printf("Service (5%%):    +%8.2f%n", service);
                         System.out.printf("TOTAL DUE:       %9.2f%n", total);
                         System.out.printf("%nNutrition: %d kcal | Protein %dg | Carbs %dg | Fat %dg%n",
                                            totalKcal, totalProtein, totalCarbs, totalFat);
                         if (unfinished){
                             System.out.println("Note: undelivered items are not on this bill.");
                         }
                         System.out.println("[1] Pay now [0] Back");                        
                                int payChoice = -1;
                                while (payChoice < 0 || payChoice > 1) {
                                System.out.print("Choice: ");
                                try {
                                     payChoice = Integer.parseInt(scann.nextLine().trim());
                              } catch (NumberFormatException e) {
                                   payChoice = -1;
                              }
                                if (payChoice < 0 || payChoice > 1) {
                                    System.out.println("Enter 0 or 1.");
                              }
                           }
                         if (payChoice == 1){
                           double paid = -1;
                           while (paid < total){
                               System.out.print("Amount recieved: ");
                             try {
                             paid = Double.parseDouble(scann.nextLine().trim());
                             } catch (NumberFormatException e){
                              System.out.println("Invalid amount.");
                              paid = -1;
                              continue;
                             }
                             if (paid < total){
                                 System.out.printf("Insuficient. Amount due: %.2f%n", total);
                             }
                           }
                             System.out.printf("Change: %.2f%n", paid - total);
                             System.out.println("Thank you for dining with us!");
                             
                             //release the table
                             for (int i = 0; i < items; i++){
                                 qty[table][i] = 0;
                                 status[table][i] = -1;
                                }
                             occupied[table] = false;
                             inMenu = false;
                          }
                        }
                     break;
                     }
                     default:
                         inMenu = false;                                                   
                      }                
                   }
                    break;
                 }              
                
                   
               //staff
               case 2: {             
                   boolean Loggedin = false;
                   boolean Cancelled = false;
                   String Who = "";
                   int attempt = 1;               
                   System.out.println("\n======= STAFF LOGIN =======");
                   System.out.println("Leave username blank to cancel.");
                   
                   while (!Loggedin && !Cancelled && attempt <= MAX_ATTEMPTS){
                       System.out.print("Username: ");
                       String user = scann.nextLine().trim();
                       if (user.isEmpty()){
                       Cancelled = true;
                       } else {
                           System.out.print("Password: ");
                           String pass = scann.nextLine().trim();
                           
                           for (int i = 0; i < staffUser.length; i++){
                               if (staffUser[i].equals(user) && staffPass[i].equals(pass)){
                                   Loggedin = true;
                                   Who = user;                                  
                               }
                           }
                           if (Loggedin){
                               System.out.println("Welcome "+Who+".");                             
                           } else {
                               System.out.println("Invalid Username or Password. Attempt: "+attempt+" of "+MAX_ATTEMPTS+".");
                               attempt++;
                           }
                       }
                   }
                   if (!Loggedin && !Cancelled){
                       System.out.println("Too many failed attempts. Returning to main menu.");
                   }
                   //if loggedin
                   boolean Instaff = Loggedin;
                   while (Instaff) {                       
                       
                        System.out.println("\n===== STAFF (" + Who + ") =====");
                        System.out.println("[1] Set item availability  [2] View incoming orders");
                        System.out.println("[3] Advance order status   [4] Deliver ready orders");
                        System.out.println("[0] Log out");
                        
                        int staffChoice = -1;
                        while (staffChoice < 0 || staffChoice > 4) {
                            System.out.print("Choice: ");
                            try {
                                staffChoice = Integer.parseInt(scann.nextLine().trim());
                            } catch (NumberFormatException e) {
                                staffChoice = -1;
                            }
                            if (staffChoice < 0 || staffChoice > 4) {
                                System.out.println("Enter a number from 0 to 4.");
                            }
                        }
                        
                        switch (staffChoice){
                            
                            case 1:{
                                for (int i = 0; i < items; i++){
                                System.out.printf("#%-2d %-16s %s%n", i + 1, name[i],
                                            available[i] ? "[Available]" : "[UNAVAILABLE]");
                                }
                                int item = -1;
                                while (item < 0 || item > items) {
                                    System.out.print("Item # to choose (0 to cancel): ");
                                    try {
                                        item = Integer.parseInt(scann.nextLine().trim());
                                    } catch (NumberFormatException e) {
                                        item = -1;
                                    }
                                    if (item < 0 || item > items) {
                                        System.out.println("Enter a number from 0 to " + items + ".");
                                    }
                                }
                                if (item != 0) {
                                    int i = item - 1;
                                    available[i] = !available[i];
                                    System.out.println(name[i] + " is now "
                                            + (available[i] ? "AVAILABLE." : "UNAVAILABLE."));
                                }
                                break;
                            }
                            
                            case 2:{
                                boolean anyOrder = false;
                                for (int t = 1; t <= TABLES; t++) {
                                    boolean header = false;
                                    for (int i = 0; i < items; i++) {
                                        if (status[t][i] >= 0) {
                                            if (!header) {
                                                System.out.println("\nTable " + t + ":");
                                                header = true;
                                            }
                                            System.out.printf("  #%-2d %-16s x%-2d [%s]%n", i + 1, name[i],
                                                    qty[t][i], STATUS_NAME[status[t][i]]);
                                            anyOrder = true;
                                        }
                                    }
                                }
                                if (!anyOrder) {
                                    System.out.println("No orders.");
                                }
                                break;
                            }
                            
                            case 3: {
                                int t = -1;
                                while (t < 1 || t > TABLES) {
                                    System.out.print("Table #: ");
                                    try {
                                        t = Integer.parseInt(scann.nextLine().trim());
                                    } catch (NumberFormatException e) {
                                        t = -1;
                                    }
                                    if (t < 1 || t > TABLES) {
                                        System.out.println("Enter a number from 1 to " + TABLES + ".");
                                    }
                                }
                                int moved = 0;
                                for (int i = 0; i < items; i++) {
                                    if (status[t][i] == 0 || status[t][i] == 1) {
                                        status[t][i]++;
                                        System.out.println(name[i] + " -> " + STATUS_NAME[status[t][i]]);
                                        moved++;
                                    }
                                }
                                if (moved == 0) {
                                    System.out.println("Nothing to advance for Table " + t + ".");
                                }
                                break;
                            }
                            
                            case 4:{
                                System.out.println("\nDELIVERY QUEUE (ready orders):");
                                boolean anyReady = false;
                                for (int t = 1; t <= TABLES; t++) {
                                    int readyPlates = 0;
                                    for (int i = 0; i < items; i++) {
                                        if (status[t][i] == 2) {
                                            readyPlates += qty[t][i];
                                        }
                                    }
                                    if (readyPlates > 0) {
                                        System.out.println("  Table " + t + ": " + readyPlates + " plate(s)");
                                        anyReady = true;
                                    }
                                }
                                if (!anyReady) {
                                    System.out.println("  (empty)");
                                } else {
                                    int t = -1;
                                    while (t < 1 || t > TABLES) {
                                        System.out.print("Deliver to table #: ");
                                        try {
                                            t = Integer.parseInt(scann.nextLine().trim());
                                        } catch (NumberFormatException e) {
                                            t = -1;
                                        }
                                        if (t < 1 || t > TABLES) {
                                            System.out.println("Enter a number from 1 to " + TABLES + ".");
                                        }
                                    }
                                    int delivered = 0;
                                    int totalDelivered = 0;
                                    for (int i = 0; i < items; i++) {
                                        if (status[t][i] == 2) {
                                            status[t][i] = 3;
                                            delivered += qty[t][i];
                                        }
                                        if (status[t][i] == 3) {
                                            totalDelivered += qty[t][i];
                                        }
                                    }
                                    System.out.println(delivered + " plate(s) delivered to Table " + t + ".");
                                    System.out.println("Total delivered at Table " + t + ": " + totalDelivered);
                                }
                                break;
                            }
                            // [0] Log out
                            default:
                                Instaff = false;
                                System.out.println("Logged out.");
                        }
                        
                   }
                   break;
               }
               // [0] Exit the program
                default:
                    running = false;
           } 
       }     
         System.out.println("Goodbye.");
        scann.close();  
    }
}
       

