package libraryItem;

import member.Member;

public class Library {

    private int itemsCount =0;
    private int membersCount=0;

    private LibraryItem[] items = new LibraryItem[10];

    private Member[] members = new Member[10];

    public boolean addItem(LibraryItem item){
        //not null
        if(item==null){
            return false;
        }
        //available space
        if(itemsCount>=items.length){
            System.out.println("Library is full.");
            return false;
        }
        //unique id
        for(int i=0; i<itemsCount; i++){
            if(items[i].getCatalogueId()==item.getCatalogueId()){
                System.out.println("ID already exists.");
                return false;
            }
        }
        items[itemsCount]=item;
        itemsCount++;
        return true;
    }

    public boolean registerMember(Member member){
        if(member==null){
            return false;
        }
        if(membersCount>=members.length){
            System.out.println("No enough space.");
            return false;
        }
        for(int i=0; i<membersCount; i++){
            if(members[i].getMembershipId()==member.getMembershipId()) {
                System.out.println("ID already exists.");
                return false;
            }
        }
        members[membersCount]=member;
        membersCount++;
        return true;
    }

    public LibraryItem findItem(int id) {
        int matchItemIndex = -1;
        for (int i = 0; i < itemsCount; i++) {
            if (items[i].getCatalogueId() == id) {
                matchItemIndex = i;
                break;
            }
        }
        if (matchItemIndex == -1) {
            System.out.println("ID not found.");
            return null;
        } else {
            return items[matchItemIndex];
        }
    }

    public Member findMember(int id) {
        int matchMemberIndex = -1;
        for (int i = 0; i < membersCount; i++) {
            if (members[i].getMembershipId() == id) {
                matchMemberIndex = i;
                break;
            }
        }
        if (matchMemberIndex == -1) {
            System.out.println("ID not found.");
            return null;
        } else {
            return members[matchMemberIndex];
        }
    }
//
//    public boolean borrowItem(int memberId, int itemId){
//        int matchMemberIndex=-1;
//        int matchItemIndex=-1;
//
//        //both numbers valid
//        if(memberId<=0 || itemId<=0){
//            System.out.println("Invalid memberId/itemId.");
//            return false;
//        }
//        //get item index
//        for(int i=0; i<itemsCount; i++) {
//            if (items[i].getCatalogueId() == itemId) {
//                matchItemIndex=i;
//            }
//        }
//        //get member index
//        for(int i=0; i<membersCount; i++) {
//            if (members[i].getMembershipId() == memberId) {
//                matchMemberIndex = i;
//            }
//        }
//        //memberId exist
//        if(matchMemberIndex!=-1) {
//            //member can borrow
//            if(!members[matchMemberIndex].canBorrow()){
//                System.out.println("Can't borrow.");
//                return false;
//            }
//        }else{
//            System.out.println("Member not found.");
//            return false;
//        }
//        // item exist
//        if(matchItemIndex==-1){
//            System.out.println("Item Not found.");
//            return false;
//        }
//        // item available
//        if(!items[matchItemIndex].isAvailable()){
//            System.out.println("Item isn't available.");
//            return false;
//        }
//
//        if(items[matchItemIndex].borrowBy(memberId)){
//            members[matchMemberIndex].addBorrowed();
//            return true;
//        }
//        return false;
//    }


    public boolean borrowItem(int memberId, int itemId) {

        // both numbers valid
        if (memberId <= 0 || itemId <= 0) {
            System.out.println("Invalid memberId/itemId.");
            return false;
        }

        // find item and member
        LibraryItem item = findItem(itemId);
        Member member = findMember(memberId);

        // both IDs exist
        if (item == null || member == null) {
            return false;
        }

        // member can borrow
        if (!member.canBorrow()) {
            System.out.println("Can't borrow.");
            return false;
        }

        // item available
        if (!item.isAvailable()) {
            System.out.println("Item isn't available.");
            return false;
        }

        if (item.borrowBy(memberId)) {
            member.addBorrowed();
            return true;
        }

        return false;
    }


    public double returnItem(int memberId, int itemId, int daysLate) {

        if (memberId <= 0 || itemId <= 0) {
            System.out.println("Invalid memberId/itemId.");
            return -1;
        }

        if (daysLate < 0) {
            System.out.println("Invalid number of days.");
            return -1;
        }

        // find item and member
        LibraryItem item = findItem(itemId);
        Member member = findMember(memberId);

        // both IDs exist
        if (item == null || member == null) {
            return -1;
        }

        if (!item.returnBy(memberId)) {
            System.out.println("Item not borrowed by this member.");
            return -1;
        }

        member.removeBorrowed();

        return item.calcLateFee(daysLate);
    }


//
//    public double returnItem(int memberId, int itemId, int daysLate){
//        int matchItemIndex=-1;
//        int matchMemberIndex=-1;
//
//        if(memberId<=0 || itemId<=0){
//            System.out.println("Invalid memberId/itemId.");
//            return -1;
//        }
//        if(daysLate<0){
//            System.out.println("Invalid number of days.");
//            return -1;
//        }
//        //get item index
//        for(int i=0; i<itemsCount; i++) {
//            if (items[i].getCatalogueId() == itemId) {
//                matchItemIndex=i;
//            }
//        }
//        //get member index
//        for(int i=0; i<membersCount; i++) {
//            if (members[i].getMembershipId() == memberId) {
//                matchMemberIndex = i;
//            }
//        }
//        if(matchItemIndex==-1){
//            System.out.println("Item Not found.");
//            return -1;
//        }
//        if(matchMemberIndex==-1) {
//            System.out.println("Member not found.");
//            return -1;
//        }
//        if(!items[matchItemIndex].returnBy(memberId)){
//            System.out.println("Item not borrowed by this member.");
//            return -1;
//        }
//
//        members[matchMemberIndex].removeBorrowed();
//        return items[matchItemIndex].calcLateFee(daysLate);
//    }


    public void displayItem(){
        if(itemsCount==0){
            System.out.println("There are no items");
        }
        for(int i=0; i<itemsCount; i++){
            System.out.println(items[i].getSummary());
        }
    }

    public void displayMember(){
        if(membersCount==0){
            System.out.println("There are no members");
        }
        for(int i=0; i<membersCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }
}
