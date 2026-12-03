package task.java_basic3;
import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int in_hr=sc.nextInt()*60 + sc.nextInt();
        int out_hr=sc.nextInt()*60 + sc.nextInt();
        System.out.println("working hours : "+(out_hr-in_hr)/60+" "+(out_hr-in_hr)%60);
    }
}
