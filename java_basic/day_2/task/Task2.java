
public class Task2 {
    public static void main(String[] args) {
        Printer p=new Printer();
        p.print(2.5);
        p.print(5);
        p.print("dinesh");
    }
}
class Printer{
    void print(String s){
        System.out.println("text :"+s);
    }
    void print(int i){
        System.out.println("integer :"+i);
    }
    void print(double d){
        System.out.println("decimal:"+d);
    }
}
