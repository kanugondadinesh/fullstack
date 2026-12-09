public class Task_3_14 {
    public static void main(String[] args) {
        int[]arr={
            10,20,30,40,50,60
        };
        int n=0;

        for (int i=arr.length-1;i>-1;i--){
            if(arr[i]<30)
                n++;
        }
        System.out.println(n);
    }
}
