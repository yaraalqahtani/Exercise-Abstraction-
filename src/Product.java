public  abstract class  Product {

    private String name;
//
//-price:double
    private double price;
//
//+Product()


    public Product(){

    }
    //+Product(String name, double price)

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }


//+getName():String

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
//+setName(String name):void

    public void setName(String name) {
        this.name = name;
    }
    //+getPrice():double

    public String getName() {
        return name;
    }

    //
//
//
//+getDiscount():double
    public abstract double getDiscount() ;


}
