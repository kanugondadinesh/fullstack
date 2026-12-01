package java_basic.day_4.programs;

import java.util.Scanner;

public class AverageOfFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 5 numbers: ");
        double sum = 0;
        for (int i = 0; i < 5; i++) {
            sum += sc.nextDouble();
        }
        System.out.println("Average: " + (sum / 5.0));
        sc.close();
    }
}
