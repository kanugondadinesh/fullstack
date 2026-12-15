import java.util.Scanner;

public class Task_2_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];

        for (int i = 0; i <n; i++) {
            arr[i]=sc.nextInt();            
        }
        int max=Integer.MIN_VALUE;
        int temp;
        int k=sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            temp=0;
            if(i+k>arr.length)break;
            for (int j = i; j <i+k; j++) {
                temp+=arr[j];
                
            }
            if(temp>max)max=temp;

            
        }
        System.out.println(max);

    }
}
