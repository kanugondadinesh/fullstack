import java.util.Arrays;

public class Task_3_27 {
    public static void main(String[] args) {
        int []arr={10,20,30,40,50,60,70};
        int[]nums=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            nums[i]=arr[i];
        }
        System.out.println(Arrays.toString(nums));
    }
}
