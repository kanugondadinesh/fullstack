class Calculator {
   Calculator() {
   }

   void add(int var1, int var2) {
      System.out.println(var1 + var2);
   }

   void add(int var1, int var2, int var3) {
      System.out.println(var1 + var2 + var3);
   }
}
public class Task1{
   public static void main(String[] args) {
      Calculator cal=new Calculator();
      cal.add(3,4);
      cal.add(5,87,70);
   }
}
