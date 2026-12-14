package libraryItem;

public abstract class LibraryItem {

    private int catalogueId;
    private String title;

    private String typeName;
    private double dailyLateFee;

    private int currentBorrowerId=0;

    public LibraryItem(int catalogueId, String title, String typeName, double dailyLateFee){
        setCatalogueId(catalogueId);
        setTitle(title);
        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
    }

    public void setCatalogueId(int catalogueId){
        if(catalogueId>0){
            this.catalogueId= catalogueId;
        }
        else{
            System.out.println("ID must be positive number.");
        }
    }

    public int getCatalogueId(){
        return catalogueId;
    }

    public void setTitle(String title){
        if(title!=null && !title.isBlank()){
            this.title=title;
        }
        else{
            System.out.println( "Can't be blank.");
        }
    }

    // 5 methods & 1 abstract
    public boolean isAvailable(){
        return currentBorrowerId==0;
    }

    public boolean borrowBy(int memberId){
        if(isAvailable()) {
            currentBorrowerId = memberId;
            return true;
        }
        return false;
    }

    public boolean returnBy(int memberId){
        if(currentBorrowerId==memberId) {
            currentBorrowerId = 0;
            return true;
        }
        return false;
    }

    public double calcLateFee(int lateDays){
        return lateDays*dailyLateFee;
    }


    public String getSummary(){
        return "Type: "+typeName+ "  ID: "+catalogueId+ "  Title: "+title+ "  Extra detail: "+getExtraDetail()+ "  Availability/BorrowedBy: "+currentBorrowerId;
    }

    public abstract String getExtraDetail();

}
