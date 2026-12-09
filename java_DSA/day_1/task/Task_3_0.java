import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Task_3_0 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int[] arr = new int[sc.nextInt()];
        
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        HashSet <Integer>hs=new HashSet<>();
        System.out.println("insert target : ");
        int tar=sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if(hs.contains(tar-arr[i])){
                System.out.println(arr[i]+"   " +(tar-arr[i]));
                break;
            }
            else{
                hs.add(arr[i]);
            }
        }
    }
}
