public class TextBook extends Book {
    private int standard;
    TextBook(){
        System.out.println("DC called for TestBook");
    }
    TextBook(String isbn,String bookTitle,String authorName,double price,int availableQuantity, int standard){
        super(isbn,bookTitle,authorName,price,availableQuantity);
        this.standard = standard;
    }
    public void setStandard(int standard){
        this.standard = standard;
    }
    public int getStandard(){
        return standard;
    }
    public void showDetailTextBook(){
        showDetails();
        System.out.println("Standard: "+getStandard());
    }
}
