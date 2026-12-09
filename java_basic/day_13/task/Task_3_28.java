public class Task_3_28 {
    public static void main(String[] args) {
        int []arr={10,20,30,40,50,60,70};

        for (int i =0;i<arr.length;i++) {
            arr[0]+=arr[i];
        }
        System.out.println(arr[0]);
    }
}
