package libraryItem;

public class Dvd extends LibraryItem {


    private double duration;

    public Dvd(int id, String title, double duration){
        super(id, title, "DVD", 1.00);
        setDuration(duration);
    }

    public void setDuration(double duration){
        if(duration>0){
            this.duration = duration;
        }
        else{
            System.out.println("Invalid duration.");
        }
    }


    @Override
    public String getExtraDetail() {
        return "Duration: "+duration+" minutes";
    }



}
