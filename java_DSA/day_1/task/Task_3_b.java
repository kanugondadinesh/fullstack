import java.util.Scanner;

public class Task_3_b {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int[] arr = new int[sc.nextInt()];
        
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Tasrget : ");
        int tar=sc.nextInt();
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(tar==arr[i]+arr[j]){
                    System.out.println(arr[i]+" "+arr[j]);
                    break;
                }
            }
        }
    }
}
