public class Task_3_10 {
    public static void main(String[] args) {
        int num=11191156;
        int count=0;
        for(int i =num;i>0;i/=10){
            count=count*10+(i%10);
        }
        System.out.println(count);
    }
}
