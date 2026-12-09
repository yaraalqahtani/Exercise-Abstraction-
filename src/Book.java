public class Book extends Product{

//    -author:String
    private String author;
//
//+Book()
    public Book(){

    }
//
//+Book(String name, double price, String
//            author)

    public Book(String name, double price, String author) {
        super(name, price);
        this.author = author;
    }

//
//+getAuthor():double

    public String getAuthor() {
        return author;
    }

//
//+setAuthor(String author):void

    public void setAuthor(String author) {
        this.author = author;
    }

//
//+getDiscount():double

    @Override
    public double getDiscount() {
        return getPrice()-(getPrice()*0.15);
    }
}
