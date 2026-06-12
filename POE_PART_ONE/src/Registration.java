import java.util.Scanner;

public class Registration {

    public String userName;
    public String Password;
    public String PhoneNumber;
    public String firstName;
    public String lastName;
//Sets and checks conditions for Username must be less that or equal to 5 characters and contains underscore
    public boolean checkUsername(String Username) {
        return Username.length()<=5 && Username.contains("_");
    }

    public boolean checkPassword(String Password) {
        if (Password.length() < 8) return false;

        boolean hasUppercase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : Password.toCharArray()) {
            if (Character.isDigit(c)) hasDigit = true;
            if (Character.isUpperCase(c)) hasUppercase = true;
            if (Character.isLowerCase(c)) hasSpecial = true;
            }
        return hasDigit && hasSpecial && hasUppercase;
    }
    public boolean checkphonenumber(String PhoneNumber){
        return PhoneNumber.matches("(\\+27|0)[0-9]{9}");
    }
    public void Register(){
        Scanner M=new Scanner(System.in);

        System.out.print("enter first name: ");
        firstName=M.nextLine();
        System.out.print("enter last name: ");
        lastName=M.nextLine();
        //Username
        do{
            System.out.print("Enter Username: ");
            userName=M.nextLine();
            if(!checkUsername(userName)){
                System.out.println("Invalid Username. Please retry");
            }
        }while(!checkUsername(userName));
//Phone Number
        do{
            System.out.print("Enter Phone Number: ");
            PhoneNumber=M.nextLine();
            if(!checkphonenumber(PhoneNumber)){
                System.out.println("Invalid Phone Number. Please retry");
            }
        }while(!checkphonenumber(PhoneNumber));

        //Password
        while(true){
            System.out.print("Enter your password: ");
            Password=M.nextLine();
            if (checkPassword(Password)){
                break;
            }
            else{
                System.out.println("Incorrect password.");
                System.out.println("Password should a Capital letter, Special character or digit.");
            }
        }
        System.out.println("Registration Successful.");
    }
}