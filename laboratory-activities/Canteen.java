public class Canteen {
    public static void main(String[] args) {
        // Create MenuItems
        MenuItem item1 = new MenuItem("Pork Siomai", 40.00);
        MenuItem item2 = new MenuItem("Turon", 25.00);
        MenuItem item3 = new MenuItem("Fried Chicken with Rice", 90.00);
        MenuItem item4 = new MenuItem("Pork Tonkatsu Rice Bowl",115.00);
        MenuItem item5 = new MenuItem("Bacon Double Cheeseburger", 100.00);

        MenuItem[] menu = {item1, item2, item3, item4, item5};

        // Declare variables
        int itemNumber, quantity, totalqty;
        boolean isStudent, orderAgain = false;
        double discount, subTotal, totalAmount, totalDeduction, finalAmount;

        do {
            // Present Menu
            for (int i = 0; i < 5; i++) {
                System.out.printf("%-3d %-35s $%.2f%n", i + 1, menu[i].name, menu[i].price);
            }

            // Take order. Order consists of itemNumber, quantity, isStudent
            // Check whether the information entered is valid. Present an error message
            // If student 10% discount. If order >= 500 5% discount. If both 15% discount.
            // Customer is given a change to place additional order. 
            // If order is invalid skip the remaining process.
            // If customer chooses N stop program and do the computation
            // Display total qty of items purchased, totalAmount, totalDeduction, finalAmount

        } while (orderAgain);


    }
}

class MenuItem {
    String name;
    Double price;

    public MenuItem(String name, Double price) {
        this.name = name;
        this.price = price;
    }
}
