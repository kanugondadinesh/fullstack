public class Task_3_22 {
    public static void main(String[] args) {
        int n=100;
        int c=0;
        for(int i=n;i>0;i/=5){
            c++;
            System.out.println(i);
        }
        System.out.println(c);
    }
}
