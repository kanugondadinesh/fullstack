import java.util.Arrays;
import java.util.Scanner;

public class Task_1_6 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("enter the array length :");
        int []arr=new int[sc.nextInt()];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        int te=0;
        int arr1[]=new int[arr.length];
        for (int i = 0; i < arr1.length; i++) {
            boolean isbool=false;
            for (int j = 0; j < te; j++) {
                if(arr[i]==arr1[j]){
                    isbool=true;
                    break;

                }
            }
            if(!isbool){
                arr1[te++]=arr[i];
            }
        }
        int res[]=new int[te];
        for (int i = 0; i < res.length; i++) {
            res[i]=arr1[i];
        }
        System.out.println(Arrays.toString(res));

    }
}
