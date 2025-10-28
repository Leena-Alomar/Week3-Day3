import java.util.ArrayList;
import java.util.Scanner;
public class Store {

    private ArrayList<User> users  = new ArrayList<>();
    private ArrayList<Media> media1  = new ArrayList<>();

    public Store(){

    }

    public Store(ArrayList<User> users, ArrayList<Media> media){
        this.users=users;
        this.media1=media;
    }

    public ArrayList<User>getUser() {

        return users;
    }

    public void setUser(ArrayList<User> users) {
        this.users = users;
    }

    public ArrayList<Media> getMedia() {
        return media1;
    }

    public void setMedia(ArrayList<Media> media1) {
        this.media1 = media1;
    }

    public void addUser(User user){
        users.add(user);
    }

    public void displayUser(User user){
        System.out.println("username: "+user.getUsername()+" the email: "+user.getEmail()+"Purchaesd: "+user.getPurchaseMediaList());
    }

    public void addMedia(Media media){
        media1.add(media);
    }

    public void displayMedia(){
        for(Media media : media1){
            System.out.println(media);
        }
    }

    public String serachBook(String title){
        Scanner input=new Scanner(System.in);
        System.out.println("Please entre the title : ");
        String ti =input.nextLine();
        for(Media media : media1){
            if(media.equals(ti)){
                return "book";
            }
        }
        return " ";
    }


}
