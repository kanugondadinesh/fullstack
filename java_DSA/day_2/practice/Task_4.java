package practice;

import java.util.Arrays;

public class Task_4 {
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        int temp;
        int []num=new int[arr.length];
        num[0]=arr[0];
        for (int i = 0; i < num.length; i++) {
            temp=1;
           for (int j = 0; j < num.length; j++) {
                if(i!=j){
                    temp*=arr[j];
                }
           }
           num[i]=temp;
        }
        System.out.println(Arrays.toString(num));
    }
        

}

