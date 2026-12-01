
public class task6 {

    public static void main(String[] args) {
        Book b =new Book();
        b.display();
        Book a=new Book("rich");
        a.display();
        Book c=new Book("good ",2500.2);
        c.display();
    }
}
class Book{
    String s;
    double price;
    
    Book(){
        s="Unknown";
        price=0.0;
    }
    Book(String title){
        s=title;
        price=0.0;
    }
    Book(String title, double price){
        s=title;
        this.price=price;
    }
    void display(){
        System.out.println("title: "+s+"\nprice : "+price);
    }
}