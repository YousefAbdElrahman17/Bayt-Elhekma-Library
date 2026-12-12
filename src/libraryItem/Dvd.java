package libraryItem;

public class Dvd extends LibraryIem{


    private double duration;

    public Dvd(int id, String title, double duration){
        super(id, title, "DVD", 1.00);
        this.duration=duration;
    }


    @Override
    public String getExtraDetail() {
        return "Duration: "+duration+" minutes";
    }



}
