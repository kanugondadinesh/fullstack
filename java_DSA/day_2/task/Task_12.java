package task;

public class Task_12 {
    public static void main(String[] args) {
        int arr[]={2,4,6,8};
        int []num1=new int[arr.length];
        for (int i = 1; i < num1.length; i++) {
            num1[i]=num1[i-1]+arr[i-1];
        }
        int []num2=new int[arr.length];
        for (int i = arr.length-2; i>=0; i--) {
            num2[i]=num2[i+1]+arr[i+1];
        }
        for (int i = 0; i < num2.length; i++) {
            System.out.println(" index : "+i+"\nsum : "+num1[i]+"\nright : "+num2[i]);
        }
        
    }
}
