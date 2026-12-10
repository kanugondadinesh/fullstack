package practice;

import java.util.Arrays;

public class Task_3 {
    public static void main(String[] args) {
        int arr[]={1,1,2,4,2,2};
        int []num=new int[arr.length];
        num[0]=arr[0];
        for (int i = 1; i <arr.length; i++) {
            num[i]=num[i-1]+arr[i];
        }
        System.out.println(Arrays.toString(num));
        for (int i = 1; i < num.length-1; i++) {
            if(num[i-1]==(num[arr.length-1]-num[i])){
                System.out.println(i);
                break;
            }
        }
    }
}
