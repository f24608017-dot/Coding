class Login {
    public boolean authenticate(String username, String password) {
        return username.equals("admin") &&
               password.equals("password123");
    }
}

public class Main {
    public static void main(String[] args) {

        Login obj = new Login();

        // Test Case 1
        boolean result1 = obj.authenticate("admin", "password123");

        if(result1) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }

        // Test Case 2
        boolean result2 = obj.authenticate("admin", "wrongpass");

        if(result2) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }
    }
}
