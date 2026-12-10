package practice;

import java.util.Arrays;

public class Task_1 {
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        int []num=new int[arr.length];
        num[0]=arr[0];
        for (int i = 1; i <arr.length; i++) {
            num[i]=num[i-1]+arr[i];
        }
        int r=3;
        int l=2;
        System.out.println(Arrays.toString(num));
        int sum=0;
        if(l==0){
            sum=num[r];
        }
        else{
            sum=num[r]-num[l-1];
        }
        System.out.println(sum);

    }

    
}
