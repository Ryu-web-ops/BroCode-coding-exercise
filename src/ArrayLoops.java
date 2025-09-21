import java.util.ArrayList;
import java.util.Scanner;
import java.util.Scanner;
    public class ArrayLoops {
    public void lops (){

    Scanner scan = new Scanner(System.in);
    ArrayList <String> items = new ArrayList<>();
    ArrayList<Integer> price = new ArrayList<>();
        String order;
        int price1;
    while(true){
        System.out.println("Menu: 1. Add items 2. cart");
        int choice = scan.nextInt();
        scan.nextLine();
        if (choice == 1){
            System.out.println("Enter your order: ");
            order = scan.nextLine();

            System.out.println("Enter the price of your order: ");
            price1 = scan.nextInt();

            items.add(order);
            price.add(price1);
        }if  (choice ==2){
            String list;
            for (String p : items){
                list = p;

            }
            }


        }





    





//end bracket
}
}


