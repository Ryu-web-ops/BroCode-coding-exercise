    public class Array {
        public void array(){
//            String []cats = new String [4];
//                cats[0] ="elchalito";
//                cats[1] ="miguel";
//                cats[2] ="Torin";
//                cats[3] ="ellise";
//
//                for (int i = 0; i<cats.length; i++){
//                    System.out.print(cats[i] + "\n" );
//                }
//                System.out.println(cats [1]);
//

                //2d arrays


            String[][]students = new String [4][4];
//                                {"ryu","berador","bantayan"},
//                                {"Agubang","Amora","Bantawtaw"},
//                                {"Santiago","Corpuz","vic"},
//                                {"Santiago","Corpuz","vic"},
//                                {"Santiago","Corpuz","vic"},
//                                {"Santiago","Corpuz","vic"},
//                                };
              //row 0
            students[0][0] = "ryu";
            students[0][1] = "berador";
            students[0][2] = "bantayan";
            students[0][3] = "bantayan";

            //row 1
            students[1][0] = "Agubang";
            students[1][1] = "Amora";
            students[1][2] = "Bantawtaw";
            //row 2
            students[2][0] = "Santiago";
            students[2][1] = "Corpuz";
            students[2][2] = "vic";
            students[2][3] = "vic";

            students[2][0] = "Santiago";
            students[2][1] = "Corpuz";
            students[2][2] = "vic";
            students[2][3] = "tarub";




            //nested loop that will print the row and columns.

//            for (int i = 0; i<students.length; i++){
//                System.out.println();
//                for (int j = 0; j<students[i].length; j++){
//                    System.out.print(students[i][j] + "\n");
//                }
//            }
            System.out.println("\n"+ students[0] [1]);
            System.out.println("\n"+ students[1] [2]);
            System.out.println("\n"+ students[2] [3]);


        }
    }
