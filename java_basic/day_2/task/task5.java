
public class task5 {
    public static void main(String[] args) {
        UserRegistration ur=new UserRegistration();
        ur.register(102, "dinesh");
        ur.register("dinesh",190);
    }
}
class UserRegistration{
    void register(String name, int userId){
        System.out.println("Registered user: " + name + " with ID: " + userId);
    }
    void register( int userId,String name){
        System.out.println( "Registered ID: " + userId + " for user: " + name);
    }
}
