import java.util.Scanner;
public class MyMath {
    public void mymath(){

//        System.out.println(Math.PI);
//        System.out.println(Math.E);
//
//        double result;
//        result = Math.pow(10, 9);
//        result = Math.sqrt(9);
//        result = Math.ceil(3.14);
//        result = Math.floor(3.99);
//        result = Math.max(10,20);
//       // result = Math.min(10,20);
//
//        System.out.println(result);

        //get the hypotenuse of c: C = squareRoot of (a² + b²)
//        double a;
//        double b;
//        double result;
//
            Scanner sc = new Scanner(System.in);
//        System.out.print("Enter your A: ");
//        a = sc.nextDouble();
//        System.out.print("Enter your B: ");
//        b = sc.nextDouble();
//
//        result = Math.sqrt(Math.pow(a,2) + (Math.pow(b, 2)));
//
//        System.out.print("the C is equal to: " +result);

        //circumference = 2 * pi * radius;
        //area = pi * radius²;
        //volume = ( 4.0 / 3.0 * pi * radius 3);

        double radius;

        System.out.print("Enter value of the radius: ");
        radius = sc.nextInt();

        double circumference = 2 * Math.PI * radius;
        System.out.printf("The circumference is %.1fcm" , circumference );
        System.out.print("\n" );

        double area = Math.PI * Math.pow(radius, 2);
        System.out.printf("The area is %.1fcm", area);
        System.out.print("\n" );

        double volume = 4.0 / 3.0 * Math.PI * Math.pow(radius, 3);
        System.out.printf("The volume is %.1fcm", volume);


        sc.close();


    }
}
