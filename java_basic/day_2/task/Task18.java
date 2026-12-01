public class Task18 {
    public static void main(String[] args) {
        Student s1=new Student("Dinesh", 99);
        Student s2=new Student("abhi", 26);
        s1.showResult();
        s2.showResult();
    
    }
}
class Student{
    String name;
    double marks;
    Student(String name, double marks){
        this.name=name;
        this.marks=marks;

    }
    void showResult(){
        System.out.println(name);
        System.out.println(marks);
    }
}
