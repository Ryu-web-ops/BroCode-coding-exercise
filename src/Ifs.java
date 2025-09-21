import java.util.Scanner;

public class Ifs {
    int age;
    String name;
    boolean isStudent;



            public void ifs() {
                Scanner sc = new Scanner(System.in);

                System.out.print("Enter your name: ");
                name = sc.nextLine();

                System.out.print("Enter your age: ");
                age = sc.nextInt();

                System.out.print("Are you a student (true or false)? : ");
                isStudent = sc.nextBoolean();
                //Group1
                if (name.isEmpty()){
                    System.out.println("Please enter your name");
                }
                else {
                    System.out.println("Hello, " + name + "!");
                }

                //Group2
                if (age >= 65) {
                    System.out.println("You are adult ");
                } else if (age >= 18) {
                    System.out.println("You are minor ");
                } else if (age <= 0) {
                    System.out.println("You have not born yet");
                } else {
                    System.out.println("Your are a child");
                }

                //Group 3
                if (isStudent == true) {
                    System.out.println("You are a student");
                }
                else {
                    System.out.println("You not a student");
                }

            }
    }

