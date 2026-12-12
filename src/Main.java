import java.util.Scanner;
import static helper.HelperMethods.*;


public class Main {

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);




        // ------------- menu ----------------
        menu: while(true){
            System.out.print("""
                        ==== Bayt Al Hekma Library ====
                        1. Add item
                        2. Register member
                        3. Display items
                        4. Display members
                        5. Borrow item
                        6. Return item
                        0. Exit
                        ===================================
                        """);
            System.out.print(": ");
            int choice = Integer.parseInt(in.nextLine());
            switch(choice){
//                case 1 -> addItem();
//                case 2 -> registerMember();
//                case 3 -> displayItems();
//                case 4 -> displayMembers();
//                case 5 -> borrowItem();
//                case 6 -> returnItem();
                case 0 -> {
                    exit();
                    break menu;
                }
                default -> chooseDefault();
            }
        }

    }
}