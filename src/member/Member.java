package member;

public abstract class Member {


    private int membershipId;
    private String name;

    private String typeName;
    private int borrowingLimit;

    private int itemsHeld;

    public Member(int membershipId, String name, String typeName, int borrowingLimit){
        this.membershipId=membershipId;
        this.name=name;
        this.typeName=typeName;
        this.borrowingLimit=borrowingLimit;
    }

    public boolean canBorrow(){
        return itemsHeld<borrowingLimit;
    }



    public String getSummary(){
        return "Type: "+typeName+ " ID: "+membershipId+ " Name: "+name+ " Extra detail: "+getExtraDetail();//+ " Availability/BorrowedBy: "+borrowBy(currentBorrowerId);
    }

    public abstract String getExtraDetail();


}
