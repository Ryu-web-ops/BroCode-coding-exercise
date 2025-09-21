import java.util.Random;
public class Rand {
    public void firstRandom(){
        Random rand = new Random();

        int number1;
        int number2;
        int number3;
        int number4;
        boolean isHeads;



        number1 = rand.nextInt(1,7 );
        number2 = rand.nextInt(1,7 );
        number3 = rand.nextInt(1,7 );
        number4 = rand.nextInt(1,7 );
        isHeads = rand.nextBoolean();
            if(isHeads){
                System.out.println("Heads");
            }
            else{
                System.out.println("Tails");
            }
        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);
        System.out.println(number4);



    }
}
