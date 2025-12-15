import java.util.Scanner;

class ArrayTodo {

    private String[] todo;   
    private int size;        
    private Scanner sc = new Scanner(System.in);

    
    public ArrayTodo(int n) {
        this.todo = new String[n];
        this.size = 0;
    }

  
    public void resizeArray() {
        String[] newArray = new String[todo.length * 2];

        for (int i = 0; i < size; i++) {
            newArray[i] = todo[i];
        }

        todo = newArray;
        System.out.println("(Array Resized: New Capacity = " + todo.length + ")");
    }

   
    public void createItem() {
        System.out.print("Enter TODO item: ");
        String item = sc.nextLine();

        if (size == todo.length) {
            resizeArray();
        }

        todo[size] = item;
        size++;

        System.out.println("Item added!");
    }

  
    public void priorityItem() {
        System.out.print("Enter PRIORITY item: ");
        String item = sc.nextLine();

        if (size == todo.length) {
            resizeArray();
        }

        for (int i = size; i > 0; i--) {
            todo[i] = todo[i - 1];
        }

        todo[0] = item;
        size++;

        System.out.println("Priority item added at top!");
    }

 
    public void displayItems() {
        System.out.println(" Todo Items : ");

        if (size == 0) {
            System.out.println("No items found!");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + todo[i]);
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

        System.out.print("Enter new value: ");
        todo[index - 1] = sc.nextLine();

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

        for (int i = index - 1; i < size - 1; i++) {
            todo[i] = todo[i + 1];
        }

        size--;

        System.out.println("Item deleted!");
    }

 
    public void searchItem() {
        System.out.print("Enter item to search: ");
        String searchText = sc.next();

        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (todo[i].equalsIgnoreCase(searchText)) {
                System.out.println("Found at position " + (i + 1) + ": " + todo[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching item found!");
        }
    }

   
    public void countItems() {
        System.out.println("Total items: " + size);
    }

   
    public void clearAll() {
        size = 0;
        System.out.println("All items cleared!");
    }
}



