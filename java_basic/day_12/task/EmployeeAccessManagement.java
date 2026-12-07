class EmployeeAccount {

    int employeeId;

    String username;

    private String password;

    String accessLevel;

    EmployeeAccount(int id, String user, String pass, String level) {

        employeeId = id;

        username = user;

        password = pass;

        accessLevel = level;

    }

    void updatePassword(String oldPassword, String newPassword) {

        if (password.equals(oldPassword)) {

            password = newPassword;

            System.out.println("Password updated successfully");

        } else {

            System.out.println("Invalid old password");

        }

    }

    void displayDetails() {

        System.out.println("ID: " + employeeId + " Username: " + username + " Access Level: " + accessLevel);

    }

}

public class EmployeeAccessManagement {

    public static void main(String[] args) {

        EmployeeAccount emp1 = new EmployeeAccount(101, "dinesh", "pass123", "Admin");

        emp1.displayDetails();

        emp1.updatePassword("wrongpass", "newpass456");

        emp1.updatePassword("pass123", "newpass456");

        emp1.displayDetails();

    }

}


