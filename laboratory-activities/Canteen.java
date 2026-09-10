import java.util.Scanner;

public class Canteen {
    public static void main(String[] args) {
        // Create the scanner instance
        Scanner scanner = new Scanner(System.in);

        // Create MenuItems
        MenuItem item1 = new MenuItem("Pork Siomai", 40.00);
        MenuItem item2 = new MenuItem("Turon", 25.00);
        MenuItem item3 = new MenuItem("Fried Chicken with Rice", 90.00);
        MenuItem item4 = new MenuItem("Pork Tonkatsu Rice Bowl",115.00);
        MenuItem item5 = new MenuItem("Bacon Double Cheeseburger", 100.00);

        MenuItem[] menu = {item1, item2, item3, item4, item5};

        // Declare variables
        int itemNumber, quantity, totalQty = 0;
        boolean isStudent = false, orderAgain = true;
        double subTotal,  totalAmount = 0, totalDeduction = 0, finalAmount = 0, discount = 0;

            // Present Menu
        System.out.println("       ============ MENU ============");
        System.out.printf("%-3s %-35s %s%n", "No.", "Item", "Price");
        System.out.println("-------------------------------------------");
        for (int i = 0; i < 5; i++) {
            System.out.printf("%-3d %-35s $%.2f%n", i + 1, menu[i].name, menu[i].price);
        }

        do {
            // Take order. Order consists of itemNumber, quantity, isStudent
            System.out.println();
            System.out.print("Enter item number: ");
            itemNumber = scanner.nextInt();
            
            System.out.print("Enter quantity: ");
            quantity = scanner.nextInt();

            if ((itemNumber < 1 || itemNumber > menu.length) || (quantity < 1 || quantity > 10)) {
                System.out.println();
                System.out.println("Invalid order! Please enter a valid item and quantity.");
                continue;
            }


            System.out.print("Are you a student? (Y/N): ");
            char isStudentInput = Character.toUpperCase(scanner.next().charAt(0));
            if (isStudentInput != 'Y' && isStudentInput != 'N') {
                System.out.println("Invalid input. Please enter Y or N.");
                continue;
            }
            isStudent = (isStudentInput == 'Y');

            // Compute subtotal and the discount
            subTotal = (menu[itemNumber-1].price * quantity);

            // If student 10% discount. If order >= 500 5% discount. If both 15% discount.
            if (isStudent) {
                discount += .10;
            }
            if (subTotal >= 500) {
                discount += .05;
            }

            System.out.println();
            System.out.printf("Subtotal:     $%.2f%n", subTotal);
            totalAmount += subTotal;
            System.out.printf("Discount:     $%.2f%n", subTotal*discount);
            totalDeduction += subTotal * discount;
            subTotal -= (subTotal * discount);
            System.out.printf("Order Total:  $%.2f%n", subTotal);
            discount = 0;

            finalAmount += subTotal;
            totalQty += quantity;
            

            
            // Customer is given a change to place additional order. 

            System.out.println();
            System.out.print("Do you want to order again? (Y/N): ");
            char orderAgainInput = Character.toUpperCase(scanner.next().charAt(0));
            if (orderAgainInput != 'Y' && orderAgainInput != 'N') {
                System.out.println("Invalid input. Please enter Y or N.");
                continue;
            }
            orderAgain = (orderAgainInput == 'Y');

            // Display total qty of items purchased, totalAmount, totalDeduction, finalAmount
            if (!orderAgain) {
                System.out.println();
                System.out.println("  ============ ORDER SUMMARY ============");
                System.out.printf("%-25s %d%n", "Total items:", totalQty);
                System.out.printf("%-25s $%.2f%n", "Total before discount:", totalAmount);
                System.out.printf("%-25s $%.2f%n", "Total discount:", totalDeduction);
                System.out.printf("%-25s $%.2f%n", "Final amount:", finalAmount);
                System.out.println("Thank you for ordering!");
            }

        } while (orderAgain);

        scanner.close();
    }
}

class MenuItem {
    String name;
    double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
}
