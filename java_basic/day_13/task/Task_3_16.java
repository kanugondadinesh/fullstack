public class Task_3_16 {
    public static void main(String[] args) {
        int []arr={
            10,20,30,40,50,60,70,1
        };
        int []nums={
            10,20,30,40,50,60,70,1
        };
        for(int i =0;i<arr.length-1;i++){
            for(int j=0;j<nums.length-1;j++){
                System.out.println(arr[i]+" : "+nums[j]);
            }
        }
    }
}
