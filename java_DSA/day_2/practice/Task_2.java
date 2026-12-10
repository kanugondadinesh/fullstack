package practice;

import java.util.Arrays;

public class Task_2 {
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        int []num=new int[arr.length];
        num[arr.length-1]=arr[arr.length-1];
        for (int i = arr.length-2; i >=0; i--) {
            num[i]=num[i+1]+arr[i];
        }
        int r=3;
        int l=2;
        System.out.println(Arrays.toString(num));
        int sum=0;
        if(r==arr.length-1){
            sum=num[l];
        }
        else{
            sum=num[l]-num[r+1];
        }
        System.out.println(sum);
    }
}
