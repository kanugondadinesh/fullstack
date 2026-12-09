public class Task_3_8 {

    public static void main(String[] args) {
        int num=11111156;
        int count=1;
        for(int i =num;i>0;i/=10){
            count*=i%10;
        }
        System.out.println(count);
    }
}
