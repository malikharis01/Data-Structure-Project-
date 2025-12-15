import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayTodo arrayTodo = null;
        LinkedListTodo listTodo = new LinkedListTodo();

        int mainChoice = 0;

        while (mainChoice != 3) {

            System.out.println("Todo Main Menu : ");
            System.out.println("1 for Use Array TODO");
            System.out.println("2 for Use LinkedList TODO");
            System.out.println("3 for Exit : ");
            System.out.print("Enter choice: ");

            mainChoice = sc.nextInt();
            sc.nextLine();

       
            if (mainChoice == 1) {

                System.out.print("Enter starting size for array: ");
                int startingSize = sc.nextInt();
                sc.nextLine();

                arrayTodo = new ArrayTodo(startingSize);

                int choice = 0;

                while (choice != 9) {
                    System.out.println("\n ARRAY TODO MENU : ");
                    System.out.println("1 for Add Item");
                    System.out.println("2 for Add Priority Item");
                    System.out.println("3 for Display Items");
                    System.out.println("4 for Update Item");
                    System.out.println("5 for Delete Item");
                    System.out.println("6 for Search Item");
                    System.out.println("7 for Count Items");
                    System.out.println("8 for Clear All");
                    System.out.println("9 for Back to Main Menu");
                    System.out.print("Enter choice: ");

                    choice = sc.nextInt();
                    sc.nextLine();

                    if (choice == 1) {
                        arrayTodo.createItem();
                    } else if (choice == 2) {
                        arrayTodo.priorityItem();
                    } else if (choice == 3) {
                        arrayTodo.displayItems();
                    } else if (choice == 4) {
                        arrayTodo.updateItem();
                    } else if (choice == 5) {
                        arrayTodo.deleteItem();
                    } else if (choice == 6) {
                        arrayTodo.searchItem();
                    } else if (choice == 7) {
                        arrayTodo.countItems();
                    } else if (choice == 8) {
                        arrayTodo.clearAll();
                    } else if (choice == 9) {
                        System.out.println("Returning to Main Menu...");
                    } else {
                        System.out.println("Invalid choice!");
                    }
                }
            }

       
            else if (mainChoice == 2) {

                int choice = 0;

                while (choice != 9) {
                    System.out.println(" Linked List Todo Menu : ");
                    System.out.println("1. Add Item");
                    System.out.println("2. Add Priority Item");
                    System.out.println("3. Display Items");
                    System.out.println("4. Update Item");
                    System.out.println("5. Delete Item");
                    System.out.println("6. Search Item");
                    System.out.println("7. Count Items");
                    System.out.println("8. Clear All");
                    System.out.println("9. Back to Main Menu");
                    System.out.print("Enter choice: ");

                    choice = sc.nextInt();
                    sc.nextLine();

                    if (choice == 1) {
                        listTodo.createItem();
                    } else if (choice == 2) {
                        listTodo.priorityItem();
                    } else if (choice == 3) {
                        listTodo.displayItems();
                    } else if (choice == 4) {
                        listTodo.updateItem();
                    } else if (choice == 5) {
                        listTodo.deleteItem();
                    } else if (choice == 6) {
                        listTodo.searchItem();
                    } else if (choice == 7) {
                        listTodo.countItems();
                    } else if (choice == 8) {
                        listTodo.clearAll();
                    } else if (choice == 9) {
                        System.out.println("Returning to Main Menu...");
                    } else {
                        System.out.println("Invalid choice!");
                    }
                }
            }

            else if (mainChoice != 3) {
                System.out.println("Invalid option! Try again.");
            }
        }

        System.out.println("Exiting program... Goodbye!");
        sc.close();
    }
}
