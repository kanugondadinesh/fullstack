package java_basic.day_9.task.programs_1;

import java.util.Scanner;

public class chk_eli {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        if(sc.nextInt()>=18){
            System.out.println("eligible.............!");
        }
        else{
            System.out.println("not eligible....!");
        }
    }
}
