import java.util.Scanner;
public class login {

private String userName;
private String Password;
private String firstName;
private String lastName;

// Constructor
    public login(String userName, String Password, String firstName, String lastName) {
       this.userName=userName;
        this.Password= Password;
        this.firstName= firstName;
        this.lastName= lastName;
    }
    //Method to Attempt Login
    public String loginUser(String enteredUsername, String enteredPassword){
        if(enteredUsername.equals(this.userName)&&enteredPassword.equals(this.Password)){
            QuickChat.startChat();
            return "Welcome" + " "+ firstName+" "+lastName+" "+"Its good to see you back and bye bye";
        }
            return "Username or Password incorrect.Please Try Again";


        }
    }

