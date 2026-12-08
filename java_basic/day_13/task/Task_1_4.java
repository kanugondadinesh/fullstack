public class Task_1_4 {
    public static void main(String[] args) {
        int []arr={
            10,20,30,40,50,60,70,1
        };
        int sum=0;

        for(int i =0;i<arr.length-1;i++){
            if(arr[i]%2==0){
                sum++;
            }
        }
        System.out.println(sum);
        System.out.println(arr.length-sum);
    }
}
