import java.util.Scanner;

public class T1_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sub_tot=0;
        for( int i =1;i<6;i++){
            System.out.println("enter price  of "+i+" product  and number of quantity ");
            sub_tot+=sc.nextInt()*sc.nextInt();
        }
        double dis=(sub_tot > 3000) ? 0.05 * sub_tot : 0.0;
         double gst=sub_tot*0.18;
        System.out.println("subTotal : "+sub_tot);
        System.out.println("gst : "+gst);
        System.out.println("discount : "+dis);
        System.out.println("final bill :- " +(sub_tot+gst-dis));
    }
}
