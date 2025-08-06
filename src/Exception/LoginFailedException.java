package Exception;

public class LoginFailedException {
 public static void main(String[] args) {
     String correctUsername = "Admin";
     String correctPassword = "Admin123";

    
     String inputUsername = "Admin";     
     String inputPassword = "Admin123";  

     try {
         if (inputUsername.equals(correctUsername) && inputPassword.equals(correctPassword)) {
             System.out.println(" Login successful!");
         } else {
             throw new LoginCheck(" Invalid username or password!");
         }
     } catch (LoginCheck e) {
         System.out.println(e.getMessage());
     }
 }
}

class  LoginCheck  extends Exception {
	 public LoginCheck(String message) {
	     super(message);
	 }
	}

