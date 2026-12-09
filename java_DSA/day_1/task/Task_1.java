import java.util.Arrays;
import java.util.Scanner;

public class Task_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[sc.nextInt()];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.println("time complexity : O(n), space complexity : O(1)");
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("sum of arrray elements : " + sum);
        System.out.println("time complexity : O(n), space complexity : O(1)");
        sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("avereage of arrray elements : " + sum / arr.length);
        System.out.println("time complexity : O(n), space complexity : O(1)");
        sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                sum++;
            }
        }
        System.out.println("even arrray elements : " + sum);
        System.out.println("odd arrray elements : " + (arr.length - sum));
        System.out.println("time complexity : O(n), space complexity : O(1)");
        sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > sum) {
                sum = arr[i];
            }
        }
        System.out.println("largest  of arrray elements : " + sum);
        System.out.println("time complexity : O(n), space complexity : O(1)");
        sum = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < sum) {
                sum = arr[i];
            }
        }
        System.out.println("small of arrray elements : " + sum);
        System.out.println("time complexity : O(n), space complexity : O(1)");
        System.out.println("enter targer : ");
        sum = sc.nextInt();
        boolean foun = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == sum) {
                foun = true;
                break;
            }
        }
        System.out.println(foun ? "found" : "not found");
        System.out.println("time complexity : O(n), space complexity : O(1)");
        int pos=0;
        int neg=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                pos++;

            }
            else if(arr[i]<0)neg++;
        }
        System.out.println("positive  of arrray elements : " +pos);
        System.out.println("negitive  of arrray elements : " +neg);
        System.out.println("positive  of arrray elements : " +(arr.length-pos-neg));


        System.out.println("time complexity : O(n), space complexity : O(1)");
         for (int i = arr.length-1; i >=0 ; i--) {
            System.out.println(arr[i]);
        }
        System.out.println("time complexity : O(n), space complexity : O(1)");

        int []nums=Arrays.copyOf(arr, arr.length);
        System.out.println(Arrays.toString(nums));
        System.out.println("time complexity : O(n), space complexity : O(1)");
    }
}
