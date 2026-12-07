import java.util.Scanner;

public class T1_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("working hrs :");
        int wh=sc.nextInt();
        int sal=sc.nextInt();
        System.out.println((sal/wh)*sc.nextInt());
    }
}
