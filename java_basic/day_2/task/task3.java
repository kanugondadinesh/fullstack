
public class task3 {
    public static void main(String[] args) {
        Hdfc h=new Hdfc();
        Sbi s=new Sbi();
        System.out.println(s.getIntrestRate());
        System.out.println(h.getIntrestRate());

    }
}
class Bank {
    double getIntrestRate(){
        return 0.0;
    }
}
class Sbi extends Bank{
    double getIntrestRate(){
        return 6.5;
    }
}
class Hdfc extends Bank{
    double getIntrestRate(){
        return 7;
    }
}