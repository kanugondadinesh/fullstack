
import java.util.Scanner;
public class min_cal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int min=sc.nextInt();
        System.out.println(min/60+" hr "+ min%60);
    }
}
