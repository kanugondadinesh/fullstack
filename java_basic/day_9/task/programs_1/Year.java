package java_basic.day_9.task.programs_1;

import java.util.Scanner;

public class Year {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int days=sc.nextInt();
        String out="";
            out+="years :" +days/365+" ,";
            days%=365;
            out+="weaks : "+days/7+" , ";
        out+="days : "+ days;
        System.out.println(out);
    }
}
