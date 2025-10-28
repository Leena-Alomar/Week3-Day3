import java.util.ArrayList;
public class Movie extends Media{
    private int duration;

    public Movie(){

    }
    public Movie(int duration){
        this.duration =duration;
    }

    public Movie(int duration,String title,String auteur,String ISBN,double price){
        super(title, auteur, ISBN, price);
        this.duration =duration;
    }

    public int getDuration(){
        return duration;
    }

    public void setDuration(int duration){
        this.duration=duration;
    }

    public void Watch(User user){
        user.getPurchaseMediaList().add(this);
    }
    public void recommendSimilarMovies(ArrayList<Movie> MoiveCataloge){

    }
    public String getMediaType(){
        if(getPrice()>=15){
            return "Primum Movie";
        }
        return  "Movie";
    }


    public String toString(){
        return super.toString() + " Director : " + getAuteur() + " Duration : " + getDuration() + " mins";
    }

}
