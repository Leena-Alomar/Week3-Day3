import java.util.ArrayList;
public class Music extends Media{

    private String artist;

    public Music(){

    }

    public Music(String artist){
        this.artist=artist;
    }
    public Music(String artist,String title,String auteur,String ISBN,double price){
        super(title, auteur, ISBN, price);
        this.artist=artist;
    }


    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void listen(User user){
        user.getPurchaseMediaList().add(this);
    }

    public void genratePlayList(ArrayList<Music>musicCatalog){
        for(Media media : musicCatalog){
            if (media.getTitle().equals(getTitle())){
                System.out.println("- " + media.getTitle());
            }
        }
    }

    public String getMediaType(){
        if(getPrice()>=10){
            return "Premium Muisc";
        }
        return "Music";
    }


    public String toString(){
        return super.toString();
    }
}
