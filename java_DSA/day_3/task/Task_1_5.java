import java.util.Scanner;

public class Task_1_5 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("enter the array length :");
        int []arr=new int[sc.nextInt()];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        int lar=arr[0];
        int sl=arr[0];
        for (int i : arr) {
            if(i>lar){
                sl=lar;
                lar=i;
            }
            else if(i>sl)sl=i;
        }
        System.out.println(sl);

    }
}
