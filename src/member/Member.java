package member;

public abstract class Member {


    private int membershipId;
    private String name;

    private String typeName;
    private int borrowingLimit;

    private int itemsHeld=0;

    public Member(int membershipId, String name, String typeName, int borrowingLimit){
        setMembershipId(membershipId);
        setName(name);
        this.typeName=typeName;
        this.borrowingLimit=borrowingLimit;
    }

    public void setMembershipId(int membershipId){
        if(membershipId>0){
            this.membershipId= membershipId;
        }
        else{
            System.out.println("ID must be positive number.");
        }
    }

    public void setName(String name){
        if(name!=null && !name.isBlank()){
            this.name=name;
        }
        else{
            System.out.println( "Can't be blank.");
        }
    }

    public int getMembershipId(){
        return membershipId;
    }

    public boolean canBorrow(){
        return itemsHeld<borrowingLimit;
    }

    public void addBorrowed(){
        itemsHeld++;
    }

    public void removeBorrowed() {
        if (itemsHeld != 0) {
            itemsHeld--;
        }
    }

    public String getSummary(){
        return "Type: "+typeName+ "  ID: "+membershipId+ "  Name: "+name+ "  Extra detail: "+getExtraDetail()+ "  Items held: "+itemsHeld;
    }

    public abstract String getExtraDetail();


}
