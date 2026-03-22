


//1) Imagine a publishing company that markets both book and audiocassette versions of its works. Create a class publication that stores the title (a string) and price (type float) of a publication. From this class derive two classes: book, which adds a page count (type int), and tape, which adds a playing time in minutes (type float). Each of these three classes should have setData() functions (use function overriding) to set its data from the user at the keyboard, and a putdata() function to display its data.
public class Publication{
     String book_title;
     int book_Price;
    String cassed_title;
    int cassed_Price;
    void setdata(String book_title,
    int book_Price,
    String cassed_title,
    int cassed_Price){
        this.book_Price=book_Price;
        this.book_title=book_title;
        this.cassed_Price=cassed_Price;
        this.cassed_title=cassed_title;
        System.out.println("book "+book_Price+" title "+book_title+" cassed price "+cassed_Price+" cassed_title "+cassed_title);
    }
}
class Book extends Publication{
    int page_count;
    @Override
    void setdata(String book_title,
                 int book_Price,
                 String cassed_title,
                 int cassed_Price){
        System.out.println("From Book");
    }

}
class cassed extends  Publication{
    float playing_time;
    @Override
    void setdata(String book_title,
                 int book_Price,
                 String cassed_title,
                 int cassed_Price){
        System.out.println("From Cassed");

    }
}