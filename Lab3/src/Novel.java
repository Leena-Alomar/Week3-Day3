public class Novel extends Books{

    private String genre;

    public Novel(){

    }


    public Novel(String genre){
        this.genre=genre;
    }

    public Novel(String genre,int stock,Review[] review){
        super(stock, review);
        this.genre=genre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getMediaType(){
        return super.getMediaType();
    }


    public String toString(){
        return super.toString()+ "Genre: " + getGenre() ;
    }

}
