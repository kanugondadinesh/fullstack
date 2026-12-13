import java.util.Scanner;

public class Task_1_3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int st=sc.nextInt();
        int ed=sc.nextInt();
        int c=0;

        for (int i = st; i <=ed; i++) {
            c=0;
            for (int j = 2; j <= i; j++) {
                if(i%j==0){
                    c++;
                    if(c==2)break;
                }
            }
            if(c==1)System.out.print(i+ " ");
        }
    }
}
