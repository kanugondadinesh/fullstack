import java.util.Scanner;

public class Task_8_O {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
        int[] arr=new int[sc.nextInt()];

        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();

        }
        int max=arr[0];
        int cs=arr[0];
        int st=0;
        int ed=0;
        int ts=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>arr[i]+cs){
                cs=arr[i];
                ts=i;
            }
            else{
                cs+=arr[i];

            }  
            if(cs>max){
                max=cs;
                st=ts;
                ed=i;
            }
           
        }
        System.out.println("max profit : "+max+"\nstart index : "+st+"\nending index  :  "+ed);

        
    }
}
