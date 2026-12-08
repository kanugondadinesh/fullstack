public class Task_1_3 {
    public static void main(String[] args) {
        int []arr={
            10,20,30,40,50,60,70
        };
        int sum=0;

        for(int i =0;i<arr.length-1;i++){
            if(sum<arr[i]){
                sum=arr[i];
            }
        }
        System.out.println(sum);
    }
}
