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
            }
        }
        if (matchMemberIndex == -1) {
            System.out.println("ID not found.");
            return null;
        } else {
            return members[matchMemberIndex];
        }
    }

    public boolean borrowItem(int memberId, int itemId){
        int matchMemberIndex=-1;
        if(memberId==0 || itemId==0){
            return false;
        }
        for(int i=0; i<itemsCount; i++) {
            if (items[i].getCatalogueId() != itemId) {
                System.out.println("Item Not found.");
                return false;
            }
        }
        for(int i=0; i<membersCount; i++) {
            if (members[i].getMembershipId() == memberId) {
                matchMemberIndex = i;
            }
        }
        if(matchMemberIndex!=-1) {
            if(!members[matchMemberIndex].canBorrow()){
                System.out.println("Can't borrow.");
                return false;
            }
        }else{
            System.out.println("Member not found.");
            return false;
        }









    }










}
