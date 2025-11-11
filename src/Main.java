import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner in = new Scanner(System.in);

    //Main program
    public static void main(String[] args) {
        boolean done = false;
        String opChoice;

        do{
            displayList();
            opChoice = SafeInput.getRegExString(in, "Select: Add(A), Delete(D), Insert(I), Print(P), Quit(Q)", "[AaDdIiPpQq]");
            opChoice = opChoice.toUpperCase();

            switch (opChoice){
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    done = SafeInput.getYNConfirm(in, "Are you sure you would like to quit?");
                    break;
            }
        }while(!done);

        System.out.println("Goodbye.");
    }

    //Display list method
    private static void displayList(){
        System.out.println("\nCurrent List: ");
        if(list.isEmpty()){
            System.out.println("[List is empty]");
        }
        else{
            for(int i = 0; i < list.size(); i++){
                System.out.printf("%d: %s%n", i + 1, list.get(i));
            }
        }
        System.out.println();
    }

    //Add item method
    private static void addItem(){
        System.out.println("Enter the item to add: ");
        String item = in.nextLine();
        list.add(item);
        System.out.println("Item added!");
    }

    //Delete item method
    private static void deleteItem(){
        if(list.isEmpty()){
            System.out.println("The list is empty. Nothing to delete!");
            return;
        }

        displayList();
        int listChoice = SafeInput.getRangedInt(in, "Enter the item number to delete: ", 1, list.size());
        list.remove(listChoice - 1);
        System.out.println("Item deleted!");
    }

    //Insert item method
    public static void insertItem(){
        System.out.println("Enter your item to insert: ");
        String item = in.nextLine();

        int position = 0;
        if (!list.isEmpty()){
            position = SafeInput.getRangedInt(in, "Enter the position to insert (1 to " + (list.size() + 1) + ")", 1, list.size() + 1);
        }
        else{
            position = 1;
        }

        list.add(position - 1, item);
        System.out.println("Item inserted!");
    }

    //Print list method
    private static void printList(){
        System.out.println("\n--- Your List ---");
        if (list.isEmpty()){
            System.out.println("[List is empty]");
        }
        else{
            for(int i = 0; i < list.size(); i++){
                System.out.printf("%d: %s%n", i + 1, list.get(i));
            }
        }
        System.out.println("-----------------\n");
    }
}