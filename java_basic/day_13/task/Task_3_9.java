public class Task_3_9 {
    public static void main(String[] args) {
        int num=11191156;
        int count=0;
        for(int i =num;i>0;i/=10){
            if(count<i%10)
            count=i%10;
        }
        System.out.println(count);
    }
}
