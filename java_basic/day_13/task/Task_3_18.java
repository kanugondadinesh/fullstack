public class Task_3_18 {
    public static void main(String[] args) {
        int n=0;
        int[]arr={
            10,20,30,40,50,60
        };
        int[]nums={
            10,20,30,40,50,60
        };
        int t=20;
        for(int i =0;i<arr.length;i++){
            for(int j =0;j<nums.length;j++){
                if(nums[j]+arr[i]==t)n++;
            }
        }
        System.out.println(n);
    }
}
