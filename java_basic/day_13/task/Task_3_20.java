public class Task_3_20 {
    public static void main(String[] args) {
        int []nums={
            10,20,30,40,30,10,20
        };
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j])
                    System.out.println(nums[i]+"  is repeated at "+j);
            }
        }
    }
}
