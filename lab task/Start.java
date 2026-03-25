public class Start {
     public static void main(String[] args) {
        StoryBook bk1 = new StoryBook();
        StoryBook bk2 = new StoryBook("Book Two","Naruto","Masashi Kishimoto",430,280,"Manga");

        bk1.setIsbn("Book One");
        bk1.setBookTitle("One piece");
        bk1.setAuthorName("Eiichiro Oda");
        bk1.setPrice(450);
        bk1.setAvailableQuantity(250);
        bk1.setCategory("Manga");
        System.out.println("ISBN: "+bk1.getIsbn());
        System.out.println("Book Name: "+bk1.getBookTitle());
        System.out.println("Author Name: "+bk1.getAuthorname());
        System.out.println("Price: "+bk1.getPrice());
        System.out.println("Available Quantity: "+bk1.getAvailableQuantity());
        System.out.println("Category: "+bk1.getCategory());
        System.out.println();
        bk2.showDetailStoryBook();
        System.out.println();

        TextBook bk3 = new TextBook();
        TextBook bk4 = new TextBook("Book Four","Mastering Java","Mosharof Rubel",350,289,9);

        bk3.setIsbn("Book three");
        bk3.setBookTitle("Camplate C++");
        bk3.setAuthorName("Shourav chowdary");
        bk3.setPrice(350);
        bk3.setAvailableQuantity(280);
        bk3.setStandard(8);

        System.out.println("ISBN: "+bk3.getIsbn());
        System.out.println("Book Name: "+bk3.getBookTitle());
        System.out.println("Author Name: "+bk3.getAuthorname());
        System.out.println("Price: "+bk3.getPrice());
        System.out.println("Available Quantity: "+bk3.getAvailableQuantity());
        System.out.println("Standard: "+bk3.getStandard());
        System.out.println();
        bk4.showDetailTextBook();


    }
}
