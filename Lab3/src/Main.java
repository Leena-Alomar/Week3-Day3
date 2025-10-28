import java.awt.print.Book;
import java.util.ArrayList;
public class Main{
public static void main(String [] args) {
    Store store = new Store();
    Books book =new Books();
    Books b =new Books();
    User user =new User();
    Novel novel = new Novel();
    AcademicBook a =new AcademicBook();

    novel.setTitle("Please Look After Mom");
    novel.setAuteur("Kyung-sook Shin");
    novel.setISBN("34987598730");
    novel.setPrice(56.4);
    novel.setStock(33);
    novel.setGenre("Drama");


    System.out.println("---------------------------------------------------------------------");
    store.addUser(user);

    System.out.println("Store media:");
    store.displayMedia();

    user.setUsername("leena");
    user.setEmail("leena@email.com");

    System.out.println("---------------------------------------------------------------------");
    book.setTitle("Please look after mom");
    book.setAuteur("Kyung-sook Shin");
    book.setPrice(56.4);
    book.setISBN("34987598730");
    book.setStock(33);
    Review review =new Review("leena",5,"nice!");
    Review review2 =new Review("sara",4,"good book");
    book.addReview(review);
    book.addReview(review2);

    novel.addReview(review);
    System.out.println(novel);

    System.out.println(book.getReviews());
    System.out.println("The Average rating is: "+book.getAverageRating());
    System.out.println("is it best seller?: "+book.isBestSeller());
    book.restock(23);
    System.out.println("media type: "+ book.getMediaType());
    System.out.println(book.toString());
    System.out.println("---------------------------------------------------------------------");

    user.addToCart(book);
    user.checkout();
    System.out.println(user.getPurchaseMediaList());
    System.out.println(user.getShoppingCart());


    System.out.println("---------------------------------------------------------------------");

    Music song1 = new Music("Ed Sheeran", "Shape of You", "Ed Sheeran", "003", 11.0);
    Music song2 = new Music("Adele", "Hello", "Adele", "001", 12.5);

    ArrayList<Music> musicCatalog = new ArrayList<>();
    musicCatalog.add(song1);
    musicCatalog.add(song2);

    song1.listen(user);
    System.out.println(user.getPurchaseMediaList());
    song1.genratePlayList(musicCatalog);

    System.out.println("---------------------------------------------------------------------");
    Movie movie = new Movie(130,"movie1","authur1","98986743",55.4);
    user.addToCart(movie);
    user.checkout();
}
}
