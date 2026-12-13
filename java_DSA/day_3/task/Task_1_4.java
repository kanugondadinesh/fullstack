import java.util.Scanner;

public class Task_1_4 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int st=sc.nextInt();
        int num=st;

        int len=String.valueOf(st).length();

        int c=0;
        while (st>0) {
            c+=Math.pow(st%10,len);
            st/=10;
        }
        System.out.println(c==num?"amstrong number ":"not an amstrong number");
    }
}
