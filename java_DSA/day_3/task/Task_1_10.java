import java.util.Arrays;
import java.util.Scanner;

public class Task_1_10 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("enter the array length :");
        int []arr=new int[sc.nextInt()];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j <=arr.length; j++) {
                System.out.println(Arrays.toString(Arrays.copyOfRange(arr, i, j)));
            }
        }
    }
}
