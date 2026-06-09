package task2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> students = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Search Student");
            System.out.println("4.Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

            case 1:

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                students.add(name);

                System.out.println("Student Added");
                break;

            case 2:

                System.out.println("Students List");

                for(String s : students) {
                    System.out.println(s);
                }

                break;

            case 3:

                System.out.print("Search Name: ");
                String search = sc.nextLine();

                if(students.contains(search)) {
                    System.out.println("Found");
                }
                else {
                    System.out.println("Not Found");
                }

                break;

            case 4:

                System.out.println("Exiting...");
                break;

            default:
                System.out.println("Invalid Choice");
            }

        } while(choice != 4);

        sc.close();
    }
}