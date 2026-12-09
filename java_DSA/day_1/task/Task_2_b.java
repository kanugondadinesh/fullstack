import java.util.Scanner;

public class Task_2_b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[sc.nextInt()];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("duplicates");
        for(int i =0;i<arr.length;i++){
            for (int j = i; j < arr.length; j++) {
                if(i!=j &&arr[i]==arr[j]){
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }
}
