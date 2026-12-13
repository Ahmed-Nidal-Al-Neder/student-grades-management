package chapter2Assignment_;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Please Enter Bag Capacity: ");
        int capacity = in.nextInt();
        in.nextLine();

        GradeManager manager = new GradeManager(capacity);
        boolean userSelect = true;

        while (userSelect) {
            System.out.println("\n----- Student Grades Management System -----");
            System.out.println("---------------------------------");
            System.out.println("1. Add Student");
            System.out.println("2. Display Bag Size & Status");
            System.out.println("3. Search Student  ");
            System.out.println("4. Check Frequency");
            System.out.println("5. Remove Student from Bag");
            System.out.println("6. Statistical Analysis");
            System.out.println("7. Display All Student Records");
            System.out.println("8. Exit");
            System.out.println("---------------------------------");
            System.out.print("Enter selected value: ");

            int userSelectList = in.nextInt();
            in.nextLine();

            switch (userSelectList) {
                case 1:
                    System.out.print("Please enter Student ID: ");
                    String id = in.nextLine();
                    System.out.print("Please enter Student Name: ");
                    String name = in.nextLine();
                    System.out.print("Please enter Grade (0-100): ");
                    double grade = in.nextDouble();
                    in.nextLine();

                    if (grade < 0 || grade > 100) {
                        System.out.println("... Invalid Grade! Must be 0 to 100 ...");
                        break;
                    }

                    manager.addStudent(id, name, grade);
                    break;

                case 2:
                    System.out.println("Current Bag Size: " + manager.getStudentBag().Size());
                    System.out.println("Is Bag Empty? " + manager.getStudentBag().IsEmpty());
                    System.out.println("Is Bag Full? " + manager.getStudentBag().IsFull());
                    break;

                case 3:
                    System.out.print("Enter Student Name or ID to search: ");
                    String searchInput = in.nextLine();
                    manager.searchStudent(searchInput);
                    break;

                case 4:
                    System.out.print("Enter Student Name or ID to check frequency: ");
                    String freqInput = in.nextLine();
                    manager.checkFrequency(freqInput);
                    break;

                case 5:
                    System.out.print("Enter Student Name or ID to remove: ");
                    String removeInput = in.nextLine();
                    manager.removeStudent(removeInput);
                    break;

                case 6:
                    manager.displayStatistics();
                    
                    break;

                case 7:
                    manager.displayAll();
                    break;

                case 8:
                    userSelect = false;
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("... Invalid Choice ...");
            }
        }
    }
}