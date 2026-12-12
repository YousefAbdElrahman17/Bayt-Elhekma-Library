package libraryItem;
import helper.HelperMethods;

public abstract class LibraryIem {

    private int catalogueId;
    private String title;

    private String typeName;
    private double dailyLateFee;

    private int currentBorrowerId=0;

    public LibraryIem(int catalogueId, String title, String typeName, double dailyLateFee){
        this.catalogueId = catalogueId;
        this.title = title;
        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
    }

    // 5 methods & 1 abstract
    public boolean isAvailable(){
        return currentBorrowerId!=0;
    }

    public boolean borrowBy(int memberId){
        currentBorrowerId = memberId;
        return isAvailable();
    }

//    public boolean returnBy(int memberId){
//        currentBorrowerId=0;
//        return isAvailable();
//    }

    public double calcLateFee(int lateDays){
        return lateDays*dailyLateFee;
    }


    public String getSummary(){
        return "Type: "+typeName+ " ID: "+catalogueId+ " Title: "+title+ " Extra detail: "+getExtraDetail()+ " Availability/BorrowedBy: "+borrowBy(currentBorrowerId);
    }

    public abstract String getExtraDetail();


}
