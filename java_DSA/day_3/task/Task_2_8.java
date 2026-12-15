import java.util.Scanner;

public class Task_2_8
 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];

        for (int i = 0; i <n; i++) {
            arr[i]=sc.nextInt();            
        }
        int max=0;
        int st=-1;int ed=-1;
        int temp;

        for (int i = 0; i < arr.length; i++) {
            temp=0;
            for (int j = i; j < arr.length; j++) {
                if(arr[j]<=0)break;
                temp++;
                if(temp>max){
                    max=temp;
                    st=i;
                    ed=j;

                }
            }

            
        }
        System.out.println(max);
        System.out.println(st);
        System.out.println(ed);

    }
}
