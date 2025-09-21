import java.util.ArrayList;
import java.util.Scanner;

public class SevenEleven {
    static void Myshop() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> items = new ArrayList<>();
        ArrayList<Integer> price = new ArrayList<>();
//    String name;
//    double price;
        while (true) {
            System.out.println("1. add to cart: || 2. Cart || 3. Check Out");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1){
                System.out.print("Item name: ");
                String name = scanner.nextLine();

                System.out.print("Item price: ");
                int value = scanner.nextInt();

                items.add(name);
                price.add(value);

                //listing the items from the cart.
            }else if (choice ==2){
                System.out.println("\nCART:");
                for (int i = 0; i < items.size(); i++) {
                    System.out.println(items.get(i) + " - " + price.get(i));

                 //int total = price.get(i);
                 //System.out.println("Total: " );

             } int sum = 0;
                for (int g : price){
                    sum += g;
                }
                System.out.println("-------------------------");
                System.out.println("Totat: " + sum + "PHP");
            }else if (choice ==3){
                System.out.println("Thanks for shopping");
                break;
            }

        }

    }
}