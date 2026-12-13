import libraryItem.*;
import member.Member;
import member.Student;
import member.Teacher;

import java.util.Scanner;


public class Main {

    static Scanner in = new Scanner(System.in);

    public static void main(String[] args){

        Library library = new Library();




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
                case 1 -> addItem(library);
                case 2 -> registerMember(library);
                case 3 -> displayItems(library);
                case 4 -> displayMembers(library);
                case 5 -> borrowItem(library);
                case 6 -> returnItem(library);
                case 0 -> {
                    exit();
                    break menu;
                }
                default -> chooseDefault();
            }
        }

    }

    public static boolean addItem(Library library){
        int choice=0;
        System.out.print("""
                1.Book
                2.Magazine
                3.Dvd
                """);
        do{
        System.out.print("choose item by number: ");
        choice = Integer.parseInt(in.nextLine());
            if(choice>3 || choice<1){
                System.out.println("Invalid option.");
            }
            else{
                break;
            }
        }while (true);
        int catalogueId;
        String title;
        String author;
        int issue;
        double duration;

        // validate is very hard without try/catch
        do{
            System.out.print("Id: ");
            catalogueId=Integer.parseInt(in.nextLine());
            if(catalogueId>0){
                break;
            }else {
                System.out.println("ID must be positive number.");
            }
        }while (true);

        do{
            System.out.print("Title: ");
            title=in.nextLine();
            if(title!=null && !title.isBlank()){
                break;
            }else {
                System.out.println("Can't be blank.");
            }
        }while (true);

        //System.out.print("Extra detail: ");

        switch (choice) {
            case 1 -> {
                do {
                    System.out.print("Author: ");
                    author = in.nextLine();
                    if (author != null && !author.isBlank()) {
                        break;
                    } else {
                        System.out.println("Can't be blank.");
                    }
                } while (true);
                Book book = new Book(catalogueId, title, author);
                return library.addItem(book);
            }
            case 2 -> {
                do {
                    System.out.print("Issue: ");
                    issue = Integer.parseInt(in.nextLine());
                    if (issue > 0) {
                        break;
                    } else {
                        System.out.println("Issue must be positive number.");
                    }
                } while (true);
                Magazine magazine = new Magazine(catalogueId, title, issue);
                return library.addItem(magazine);
            }
            case 3 -> {
                do {
                    System.out.print("Duration: ");
                    duration = Double.parseDouble(in.nextLine());
                    if (duration > 0) {
                        break;
                    } else {
                        System.out.println("Duration must be positive number.");
                    }
                } while (true);
                Dvd dvd = new Dvd(catalogueId, title, duration);
                return library.addItem(dvd);
            }
            default -> {
                return false;
            }
        }
    }

    public static boolean registerMember(Library library){
        int choice=0;
        System.out.print("""
                1.Teacher
                2.Student
                """);
        do{
            System.out.print("choose item by number: ");
            choice = Integer.parseInt(in.nextLine());
            if(choice>2 || choice<1){
                System.out.println("Invalid option.");
            }
            else{
                break;
            }
        }while (true);
        int memberId;
        String name;
        String department;
        int grade;

        do{
            System.out.print("Id: ");
            memberId=Integer.parseInt(in.nextLine());
            if(memberId>0){
                break;
            }else {
                System.out.println("ID must be positive number.");
            }
        }while (true);

        do{
            System.out.print("Name: ");
            name=in.nextLine();
            if(name!=null && !name.isBlank()){
                break;
            }else {
                System.out.println("Can't be blank.");
            }
        }while (true);
        switch (choice) {
            case 1 -> {
                do {
                    System.out.print("Department: ");
                    department = in.nextLine();
                    if (department != null && !department.isBlank()) {
                        break;
                    } else {
                        System.out.println("Can't be blank.");
                    }
                } while (true);
                Teacher teacher = new Teacher(memberId, name, department);
                return library.registerMember(teacher);
            }
            case 2 -> {
                do {
                    System.out.print("Grade: ");
                    grade = Integer.parseInt(in.nextLine());
                    if (grade>1 && grade<=12) {
                        break;
                    } else {
                        System.out.println("Grade from 1 to 12.");
                    }
                } while (true);
                Student student = new Student(memberId, name, grade);
                return library.registerMember(student);
            }
            default -> {
                chooseDefault();
                return false;
            }
        }
    }


    public static void displayItems(Library library){
        library.displayItem();
    }

    public static void displayMembers(Library library){
        library.displayMember();
    }

    public static boolean borrowItem(Library library){

        int memberId;
        int itemId;

        do{
            System.out.print("MemberId: ");
            memberId=Integer.parseInt(in.nextLine());
            if(memberId>0){
                break;
            }else {
                System.out.println("ID must be positive number.");
            }
        }while (true);
        do{
            System.out.print("ItemId: ");
            itemId=Integer.parseInt(in.nextLine());
            if(itemId>0){
                break;
            }else {
                System.out.println("ID must be positive number.");
            }
        }while (true);

        return library.borrowItem(memberId,itemId);
    }

    public static double returnItem(Library library){

        int memberId;
        int itemId;
        int daysLate;

        do{
            System.out.print("MemberId: ");
            memberId=Integer.parseInt(in.nextLine());
            if(memberId>0){
                break;
            }else {
                System.out.println("ID must be positive number.");
            }
        }while (true);
        do{
            System.out.print("ItemId: ");
            itemId=Integer.parseInt(in.nextLine());
            if(itemId>0){
                break;
            }else {
                System.out.println("ID must be positive number.");
            }
        }while (true);
        do{
            System.out.print("DaysLate: ");
            daysLate=Integer.parseInt(in.nextLine());
            if(daysLate>=0){
                break;
            }else {
                System.out.println("DaysLate mustn't be negative number.");
            }
        }while (true);

        return library.returnItem(memberId,itemId,daysLate);
    }

    public static void exit(){
        System.out.println("Goodbye!");
    }

    public static void chooseDefault(){
        System.out.println("Invalid option.");
    }
}