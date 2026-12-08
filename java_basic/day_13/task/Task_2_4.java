public class Task_2_4 {
    public static void main(String[] args) {
        int []arr={
            10,20,30,40,50,60,70,10
        };
        int ele=0;
        for(int i =0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    System.out.println("contain douplicates");;
                }
            }
        }
    }
}
