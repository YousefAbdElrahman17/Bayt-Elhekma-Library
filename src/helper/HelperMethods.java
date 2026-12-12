package helper;

import java.util.Scanner;

public class HelperMethods {
    Scanner in = new Scanner(System.in);
    static Scanner inStatic = new Scanner(System.in);

    // ============== Main - menu =================
    public static void addItem(){

    }

    public static void registerMember(){

    }

    public static void displayItems(){

    }

    public static void displayMembers(){

    }

    public static void borrowItem(){

    }

    public static void returnItem(){

    }

    public static void exit(){
        System.out.println("Goodbye!");
    }

    public static void chooseDefault(){
        System.out.println("Invalid option.");
    }



    // validation
    public static String returnText(String text){
        if(text!=null && !text.isBlank()){
            return text;
        }
        else{
            return "Can't be blank.";
        }
    }

    public static boolean isIntPositive(int num){
        return num>0;
    }

    public static boolean isDoublePositive(double num){
        return num>0;
    }

    public static boolean isIntNotNegative(int num){
        return num>=0;
    }

    public static int readInt(Scanner in, String prompt){
        System.out.println(prompt);
        while(!in.hasNextInt()){
            System.out.println("Enter a valid number.");
            in.nextLine();
            System.out.println(prompt);
        }
        int num = Integer.parseInt(in.nextLine());
        return num;
    }

    public static double readDouble(Scanner in, String prompt){
        System.out.println(prompt);
        while(!in.hasNextDouble()){
            System.out.println("Enter a valid number.");
            in.nextDouble();
            System.out.println(prompt);
        }
        double num = Double.parseDouble(in.nextLine());
        return num;
    }



    // ============= Search =============
    public void searchItem(){

    }

    public void searchMember(){

    }



}
