public class Book {
    String title;
    String author;
    double price;
    public Book(){
        this("Unknow","Unknow",0.0);
    }
    public Book(String title,String author,double price){
        this.title=title;
        this.author=author;
        this.price=price;
    }
    public void displayDetails(){
        System.out.println("Title = "+title);
        System.out.println("Author = "+author);
        System.out.println("Price = "+price);
    }
    public void updatePrice(double newPrice){
        this.price=newPrice;
    }
    public  void appliedDiscount(double discount){
        if(discount>0&&discount<100){
            double disprice=price*((100-discount)/100);
            this.updatePrice(disprice);
            System.out.println("Discount = "+discount);
            System.out.println("Price = "+price);
        }
        else{
            System.out.println("invalid discount");
        }
    }
}
