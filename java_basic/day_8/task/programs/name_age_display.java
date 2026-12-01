package java_basic.day_4.programs;

import java.util.Scanner;

public class name_age_display {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String name= sc.nextLine();
        int age=sc.nextInt();
        String dep=sc.nextLine();
        System.out.println("name :" +name+"\n age "+age+"\n dept :"+dep);
    }
}
