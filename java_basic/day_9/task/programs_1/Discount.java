package java_basic.day_9.task.programs_1;

import java.util.Scanner;

public class Discount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int tb=sc.nextInt();
        int d=sc.nextInt();
        System.out.println(tb-(tb/d));
        
    }
    
}
