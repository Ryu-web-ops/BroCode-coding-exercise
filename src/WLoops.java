import java.util.Scanner;
public class WLoops {
    public void loops(){
    Scanner sc = new Scanner(System.in);
//    String name = " ";
//
//    //while & do while loops
//  do{
//        System.out.print("Enter your name: ");
//        name = sc.nextLine();
//    } while (name.isBlank());
//    System.out.println("Hello " +name);
//
//    //for loops
//    for (int index = 10; index >= 0; index--){
//        System.out.println(index);
//    }
//    System.out.print("Happy new year " + name);
//
//
//    //Nested loops = loops inside another loops.

        //int columns;
        int rows;
        String symbols = " ";

//        System.out.print("Enter the number of rows: ");
//        columns = sc.nextInt();
        System.out.print("Enter the number of columns: ");
        rows = sc.nextInt();
        System.out.print("Enter the symbols: ");
        symbols = sc.next();

        //
        for (int i = 0; i<=rows; i++){
            System.out.println("");
            for (int j = 0; j<=i; j++){
                System.out.print(symbols);
            }
        }

        sc.close();
    }
}
