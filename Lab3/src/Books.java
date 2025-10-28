import java.util.ArrayList;

public class Books extends Media{
    private int stock;
    private ArrayList<Review> reviews=new ArrayList<>();

    public Books(){

    }

    public void setReview(ArrayList<Review> reviews) {
        this.reviews = reviews;
    }

    public Books(int stock, Review[] reviews){
        this.stock=stock;
//        this.reviews=reviews;
    }

    public Books(int stock,ArrayList<Review> reviews,String title,String auteur,String ISBN,double price){
        super(title, auteur, ISBN, price);
        this.stock=stock;
        this.reviews=reviews;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public ArrayList<Review> getReviews() {
        return reviews;
    }
    public void addReview(Review review){
        reviews.add(review);
    }

    public double getAverageRating(){
        int count=0;
        int sum=0;
        for(Review review : reviews){
            sum+=review.getRating();
            count++;
        }
        return  sum/count;
    }

    public void purchase(User user){
        user.getPurchaseMediaList().add(this);
        setStock(stock-1);
        System.out.println("You bought : "+getTitle());
    }

    public void restock(int quantity){
        stock+=quantity;
        System.out.println("The book: "+getTitle()+" has been restock !: "+stock);
    }

    public boolean isBestSeller(){
        if(getAverageRating()>=4.5){
            return true;
        }
        return false;
    }

    public String getMediaType(){
        if(isBestSeller()){
            return "Best Seller Book";
        }
        return  "Book";
    }

    public String toString(){
        return "The Stock is: "+getStock()+" The Average Rating is : "+getAverageRating()+"\n The Reviews is: "+getReviews()+super.toString()+"\n";
    }
}
