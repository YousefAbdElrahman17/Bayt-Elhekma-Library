package helper;

import libraryItem.LibraryItem;
import member.Member;

import java.util.Scanner;

public class HelperMethods {
    static Scanner in = new Scanner(System.in);

//    // validation
//    public static String returnText(String text){
//        if(text!=null && !text.isBlank()){
//            return text;
//        }
//        else{
//            return "Can't be blank.";
//        }
//    }
//
//    public static boolean isIntPositive(int num){
//        return num>0;
//    }
//
//    public static boolean isDoublePositive(double num){
//        return num>0;
//    }
//
//    public static boolean isIntNotNegative(int num){
//        return num>=0;
//    }

    public static String readNonBlank(Scanner in){
        while (true) {
            String input = in.nextLine();
            if(!input.isBlank()){
                return input;
            }
            System.out.print("Can't read blank, try again: ");
        }
    }


    public static int readInt(Scanner in){
        while(true){
            try{
               return Integer.parseInt(in.nextLine());
            }catch(NumberFormatException e){
                System.out.print("Invalid input, enter a number: ");
            }
        }
    }

    public static double readDouble(Scanner in){
        while (true){
            try{
                return Double.parseDouble(in.nextLine());
            }catch(NumberFormatException e){
                System.out.print("Invalid input, enter a number: ");
            }
        }
    }

//
//    public static double readDouble(Scanner in, String prompt){
//        System.out.println(prompt);
//        while(!in.hasNextDouble()){
//            System.out.println("Enter a valid number.");
//            in.nextDouble();
//            System.out.println(prompt);
//        }
//        double num = Double.parseDouble(in.nextLine());
//        return num;
//    }



//    // ============= Search =============
//    public void searchItem(){
//
//    }
//
//    public void searchMember(){
//
//    }



}
