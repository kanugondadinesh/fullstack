import java.util.HashSet;
import java.util.Scanner;

public class Task_2_o {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[sc.nextInt()];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("douplicaes ");
        HashSet <Integer> hs=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(hs.contains(arr[i])){
                System.out.println(arr[i]);
            }
            else{
                hs.add(arr[i]);
            }
        }
    }
}
