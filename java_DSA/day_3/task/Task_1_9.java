import java.util.Arrays;
import java.util.Scanner;

public class Task_1_9 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("enter the array length :");
        int []arr=new int[sc.nextInt()];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println("Tastget :  ");
        int tar=sc.nextInt();
        int sum=0;
        boolean bo=false;
        for(int i=0;i<arr.length;i++){
            sum=0;
            for (int j = i; j < arr.length; j++) {
                sum+=arr[j];
                if (tar==sum){
                    int sarr[]=Arrays.copyOfRange(arr, i, j+1);
                    System.out.println(Arrays.toString(sarr));
                    bo=true;
                    break;
                    

                }
                else if(sum>tar)break;
                if(bo)break;
            }
        }
    }
}
