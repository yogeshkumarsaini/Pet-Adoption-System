import java.util.Scanner;

public class Admin {

    private String username = "admin";
    private String password = "1234";

    public boolean login() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Username: ");
        String u = sc.next();

        System.out.print("Password: ");
        String p = sc.next();

        if (u.equals(username) && p.equals(password)) {
            System.out.println("Login Successful");
            return true;
        } else {
            System.out.println("Invalid Login");
            return false;
        }
    }
}