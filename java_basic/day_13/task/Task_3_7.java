public class Task_3_7 {
    public static void main(String[] args) {
        int num=1905300004;
        int count=0;
        for(int i =num;i>0;i/=10){
            count++;
        }
        System.out.println(count);
    }
}
