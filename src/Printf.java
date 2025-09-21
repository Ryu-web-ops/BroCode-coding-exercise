public class Printf {
    public void Print(){
            String name = "Ryu";
            char initials = 'R';
            int age = 23;
            double height = 165.0;
            boolean isEmployed = true;

            System.out.printf("Hello, %s\n", name);
            System.out.printf("your initials is, %c\n", initials);
            System.out.printf("your age is, %d \n", age);
            System.out.printf("your height is %.1f\n", height);
            System.out.printf("You are employed %b\n", isEmployed);

                System.out.printf("%s is %d", name, age);
    }
}


