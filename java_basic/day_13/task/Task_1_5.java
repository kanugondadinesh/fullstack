public class Task_1_5 {
    public static void main(String[] args) {
        int []arr={
            10,20,30,40,50,60,70,1
        };
        int ele=10;

        for(int i =0;i<arr.length-1;i++){
            if(arr[i]==ele){
                System.out.print("Found");
                break;
            }
        }
    }
}
