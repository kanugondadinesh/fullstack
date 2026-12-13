import java.util.Scanner;

public class Task_1_2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int temp=0;
        int res=n;
        while (n>0) {
            temp= temp*10+n%10;
            n/=10;       
        }System.out.println((res==temp)?"palindrome":"not a palindrome ");


    }
}
