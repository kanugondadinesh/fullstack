import java.util.Arrays;

public class demo7 {
    public static void main(String[] args) {
        int []arr={10,20,30,40,50,60};
        int[] temp = new int[arr.length];;
        for (int i = 1; i <arr.length; i++) {
            temp[i-1]=arr[i];
            
        }
        temp[arr.length-1]=arr[0];
        System.out.println(Arrays.toString(temp));
    }
}
