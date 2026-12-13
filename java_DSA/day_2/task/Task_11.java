package task;

import java.util.Arrays;

public class Task_11 {
        public static void main(String[] args) {
            int arr[]={2,4,6,8};
            int []num1=new int[arr.length];
            num1[0]=1;
            for (int i = 1; i < num1.length; i++) {
                num1[i]=num1[i-1]*arr[i-1];
            }
            int []num2=new int[arr.length];
            num2[arr.length-1]=1;
            for (int i = arr.length-1; i >0; i--) {
                num2[i-1]=num2[i]*arr[i];
            }
            for (int i = 0; i < num2.length; i++) {
                arr[i]=num1[i]*num2[i];
            }

            System.out.println(Arrays.toString(num2));
            
        }
        

}

