package libraryItem;

public class Book extends LibraryItem {

    private String author;

    public Book(int id, String title, String author){
        super(id,title,"Book", 0.50);
        setAuthor(author);
    }

    public void setAuthor(String author) {
        if(author != null && !author.isBlank()) {
            this.author = author.strip();
        }
        else{
            System.out.println("Author can't be null.");
        }
    }


    @Override
    public String getExtraDetail() {
        return "Author: "+author;
    }
}
