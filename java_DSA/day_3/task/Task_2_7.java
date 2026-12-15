import java.util.Scanner;

public class Task_2_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];

        for (int i = 0; i <n; i++) {
            arr[i]=sc.nextInt();            
        }
        int max=arr[0];
        int st=0;int ed=0;
        int temp;

        for (int i = 0; i < arr.length; i++) {
            temp=0;
            for (int j = i; j < arr.length; j++) {
                temp+=arr[j];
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
