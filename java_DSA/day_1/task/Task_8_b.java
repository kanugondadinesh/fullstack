import java.util.Scanner;

public class Task_8_b {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
        int[] arr=new int[sc.nextInt()];

        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();

        }
        int max=Integer.MIN_VALUE;
        int st=0;
        int ed=0;
        int cs;
        for (int i = 0; i < arr.length; i++) {
            cs=0;
            for (int j = i; j < arr.length; j++) {
                cs+=arr[i];
                if(max<cs){
                    max=cs;
                    st=i;
                    ed=j;
                }
            }
           
        }
         System.out.println("start :   "+st+"\nend :  "+ed+"\nmaxprofit  :  "+max);

    }
}
