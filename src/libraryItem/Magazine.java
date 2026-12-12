package libraryItem;

public class Magazine extends LibraryItem {

    private int issueNumber;

    public Magazine(int id, String title, int issueNumber){
        super(id,title,"Magazine", 0.25);
        setIssueNumber(issueNumber);
    }


    public void setIssueNumber(int issueNumber){
        if(issueNumber>0){
            this.issueNumber = issueNumber;
        }
        else{
            System.out.println("Invalid duration.");
        }
    }

    @Override
    public String getExtraDetail() {
        return "Issue: "+issueNumber;
    }
}
