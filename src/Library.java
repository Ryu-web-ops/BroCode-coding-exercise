//
//import java.util.ArrayList;
//import java.util.Scanner;
//
//public class Library {
//
//    String studentsName;
//    String contact;
//    String book;
//    String author;
//    String date_of_return;
//
//   static Scanner scanner = new Scanner(System.in);
//   static ArrayList<String> data_students = new ArrayList<>();
//   static ArrayList<String> data_book = new ArrayList<>();
//
//
//    public Library(String studentsName, String contact, String book, String author, String date_of_return) {
//        this.studentsName = studentsName;
//        this.contact = contact;
//        this.book = book;
//        this.author = author;
//        this.date_of_return = date_of_return;
//    }
//    public static void pibro() {
//            while (true) {
//                System.out.println("1. Borrow ||  2. Return 3. Book list");
//                int choice = scanner.nextInt();
//                scanner.nextLine();
//
//                if (choice == 1) {
//                    System.out.print("Enter your name: ");
//                    studentsName = scanner.next();
//
//                    System.out.println("Enter your contact: ");
//                    contact = scanner.nextLine();
//
//                    System.out.print("Enter Title of the book: ");
//                    book = scanner.nextLine();
//
//                    System.out.print("Name of the author: ");
//                    author = scanner.nextLine();
//
//                    System.out.print("Enter Titke of the author: ");
//                    date_of_return = scanner.nextLine();
//
//
//                    //get and store user data
//                    data_students.add(studentsName);
//                    data_students.add(contact);
//
//                    //book status
//
//                    data_book.add(book);
//                    data_book.add(author);
//                    data_book.add(date_of_return);
//
//                } else if (choice == 2) {
//                    if (data_students.isEmpty()) {
//                        System.out.println("The list is empt.");
//                    }
//                    System.out.print("List of stdents borrows the book" + data_students.size() + ": ");
//                    System.out.print("Enter the data you want to remove: ");
//
//                } else if (choice == 3) {
//                    System.out.println("\nCART:");
//                    for (int i = 0; i < data_students.size(); i++) {
//                        System.out.println("Students na: " + data_students.get(i));
//
//                    }
//
//                }
//
//            }
//        }
//    }
//
//
//
