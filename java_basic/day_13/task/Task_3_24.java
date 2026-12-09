public class Task_3_24 {
    public static void main(String[] args) {
        int n=6;
        if (n > 0) {
            while (n % 2 == 0) {
                n /= 2;
            }
        }
        if (n == 1) {
            System.out.println("is a power of 2");
        } else {
            System.out.println("is not a power of 2");
        }
    }
}
