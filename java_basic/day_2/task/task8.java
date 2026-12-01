public class task8 {
    public static void main(String[] args) {
        Payment[] payments = { new CreditCard(), new UPI() };
        for(int i=0;i<=payments.length-1;i++){
            payments[i].pay(5000);
        }
    }
}
class Payment{
    void pay(double a){
        System.out.println("Processing generic payment of ₹" + a);

    }
}
class CreditCard extends Payment{
    void pay(double a){
        System.out.println("Processing generic payment of ₹" + a+ " via Credit");

    }
}
class UPI extends Payment{
    void pay(double a){
        System.out.println("Processing generic payment of ₹" + a+ " via UPI");

    } 
}

