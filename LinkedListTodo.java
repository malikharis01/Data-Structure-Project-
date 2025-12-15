import java.util.Scanner;

public class LinkedListTodo {

    class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;   
    private int size;   
    private Scanner sc = new Scanner(System.in);

    public LinkedListTodo() {
        head = null;
        size = 0;
    }

   
    public void createItem() {
        System.out.println("Enter Todo item: ");
        String item = sc.nextLine();

        Node newNode = new Node(item);

        if (head == null) {
            head = newNode;
        } else {
            Node curr = head;

            while (curr.next != null) {
                curr = curr.next;
            }

            curr.next = newNode;
        }

        size++;
        System.out.println("Item added!");
    }

    public void priorityItem() {
        
        System.out.print("Enter PRIORITY item: ");
        String item = sc.next();

        Node newNode = new Node(item);
        newNode.next = head;
        head = newNode;

        size++;
        System.out.println("Priority item added at top!");
    }

    
    public void displayItems() {
        System.out.println(" Todo itmes : ");

        if (head == null) {
            System.out.println("No items found!");
            return;
        }

        Node temp = head;
        int index = 1;

        while (temp != null) {
            System.out.println(index + ". " + temp.data);
            temp = temp.next;
            index++;
        }
    }

    
    public void updateItem() {
        displayItems();
        if (size == 0) return;

        System.out.print("Enter item number to update: ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index < 1 || index > size) {
            System.out.println("Invalid item number!");
            return;
        }

        Node curr = head;

        for (int i = 1; i < index; i++) {
            curr = curr.next;
        }

        System.out.print("Enter new value: ");
        curr.data = sc.nextLine();

        System.out.println("Item updated!");
    }

  
    public void deleteItem() {
        displayItems();
        if (size == 0) return;

        System.out.print("Enter item number to delete: ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index < 1 || index > size) {
            System.out.println("Invalid item number!");
            return;
        }

        if (index == 1) {
            head = head.next;
        } else {
            Node temp = head;

            for (int i = 1; i < index - 1; i++) {
                temp = temp.next;
            }

            temp.next = temp.next.next;
        }

        size--;
        System.out.println("Item deleted!");
    }


    public void searchItem() {
        System.out.print("Enter item to search: ");
        String searchText = sc.next();

        Node temp = head;
        int index = 1;
        boolean found = false;

        while (temp != null) {
            if (temp.data.equalsIgnoreCase(searchText)) {
                System.out.println("Found at position " + index + ": " + temp.data);
                found = true;
            }
            temp = temp.next;
            index++;
        }

        if (!found) {
            System.out.println("No matching item found!");
        }
    }

    public void countItems() {
        System.out.println("Total items: " + size);
    }

   
    public void clearAll() {
        head = null;
        size = 0;
        System.out.println("All items cleared!");
    }
}
