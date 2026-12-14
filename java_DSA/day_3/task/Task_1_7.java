import java.util.Arrays;
import java.util.Scanner;

public class Task_1_7 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        
        String str=sc.nextLine().toLowerCase();
        String str1=sc.nextLine().toLowerCase();
        char []scar=str.toCharArray();
        char []scar1=str1.toCharArray();
        Arrays.sort(scar);
        Arrays.sort(scar1);
        System.out.println(Arrays.equals(scar, scar1)?"anagram":"not an anagram");
    }
}
