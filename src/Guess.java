
import java.util.Random;
import java.util.Scanner;
public class Guess {
     public void guessingGame(){
         Random rand = new Random();
         Scanner sc = new Scanner(System.in);
         int number1;
         boolean isHeads;


         System.out.print("Please guess the number between 1 to 6: ");
         number1 = sc.nextInt();

         System.out.print("Heads or Tails? (Heads: true || Tails: false): ");
         isHeads = sc.nextBoolean();

         //guess the number
         if (number1 == rand.nextInt(1, 7)) {
             System.out.println("Congratulations! You guessed it!");

         }
         else{
             System.out.println("Sorry, you guessed it wrong!");
         }
         //head or tail
         if (isHeads == rand.nextBoolean()) {
             System.out.println("Congratulations! You guessed it!");
         }
         else{
             System.out.println("Wrong");
         }
         System.out.print("\n");
         System.out.print("the correct guess is " + rand.nextInt(1, 7) + "\n" + rand.nextBoolean());
     }
}
