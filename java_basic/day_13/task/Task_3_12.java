public class Task_3_12 {
    public static void main(String[] args) {
        int[]arr={
            10,20,30,40,50,60
        };
        int sum=0;
        for (int i=arr.length-1;i>-1;i--){
            sum+=(arr[i]);
        }
        System.out.println(sum);
    }
}
