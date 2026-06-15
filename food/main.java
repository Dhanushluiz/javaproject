package food;
 import java.util.Scanner;
 public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int choice, item, qty;
        boolean run = true;

        while (run) {
            System.out.println("\n--- ONLINE FOOD MENU ---");
            System.out.println("1. Pizza");
            System.out.println("2. Burger");
            System.out.println("3. Drinks");
            System.out.println("4. Finish Order");
            System.out.println("5. Reset");
            System.out.print("Choose option: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("1. Veg Pizza - ₹150");
                    System.out.println("2. Cheese Pizza - ₹200");
                    item = sc.nextInt();
                    System.out.print("Quantity: ");
                    qty = sc.nextInt();
                    dao.addPizza(item, qty);
                    break;

                case 2:
                    System.out.println("1. Veg Burger - ₹80");
                    System.out.println("2. Chicken Burger - ₹120");
                    item = sc.nextInt();
                    System.out.print("Quantity: ");
                    qty = sc.nextInt();
                    dao.addBurger(item, qty);
                    break;

                case 3:
                    System.out.println("1. Coke - ₹40");
                    System.out.println("2. Juice - ₹60");
                    item = sc.nextInt();
                    System.out.print("Quantity: ");
                    qty = sc.nextInt();
                    dao.addDrink(item, qty);
                    break;

                case 4:
                    System.out.println("\n--- ORDER SUMMARY ---");
                    System.out.println("Total Bill: ₹" + dao.getBill());

                    if (dao.getBill() >= 300)
                        System.out.println("Combo Suggestion: FREE Coke!");

                    System.out.println("Thank you 😊");
                    run = false;
                    break;

                case 5:
                    dao.resetOrder();
                    System.out.println("Order Reset Successfully!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
        sc.close();
    }
}
