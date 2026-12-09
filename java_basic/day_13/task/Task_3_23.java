public class Task_3_23 {
    public static void main(String[] args) {
        int num=1254655;int sum=0;
        for(int i=num;i>0;i/=10){
            sum+=i%10;
        }
        System.out.println(sum);
    }
}

