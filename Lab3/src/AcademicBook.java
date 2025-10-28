public class AcademicBook extends Books{

    private String subject;

    public AcademicBook(){

    }

    public AcademicBook(String subject){
        this.subject=subject;
    }

    public AcademicBook(String subject,int stock,Review[] review){
        super(stock, review);
        this.subject=subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMediaType(){
        return super.getMediaType();
    }


    public String toString(){
        return super.toString()+ "Subject: " + getSubject();
    }


}
