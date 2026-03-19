import java.util.Scanner;

public class passwordchecker{
    public static void main(String[] Args){
        Scanner sc = new Scanner(System.in);
        Boolean isCorrectLength = false;
        Boolean isUpperCase = false;
        Boolean isLowerCase = false;
        Boolean specialCharacter = false;
        Boolean isDigits = false;
        Boolean iscontinue = true;
        Boolean strength = false;

        
        System.out.println("Hi there, Enter your password!");
        String password = sc.nextLine();
        System.out.println("Here is your password report!");
        isStrong(strength, strength, strength, strength, strength, strength);
        

        
    }
    public static boolean correctLength(boolean isCorrectLength, String password){
        if(password.length() < 8){
            System.out.println("Your Password is too short!");
        }else{
            isCorrectLength = true;
        }
        return isCorrectLength;
    }
    public static boolean hasUpperCase(boolean isUpperCase, String password){
        for(int i = 0; i < password.length(); i++){
            if(Character.isUpperCase(password.charAt(i))){
                isUpperCase = true;
            }
        }
        return isUpperCase;
    }
    public static boolean hasLowercase(boolean isLowerCase, String password){
        for(int i = 0; i < password.length(); i++){
            if(Character.isLowerCase(password.charAt(i))){
                isLowerCase = true;
            }
        } 
        return isLowerCase;
    }
    public static boolean hasDigit(boolean isDigits, String password){
        for(int i = 0; i < password.length(); i++){
            if(Character.isDigit(password.charAt(i))){
                isDigits = true;
            }
        } return isDigits;
    }
    public static boolean hasSpecialCharacter(boolean specialCharacter, String password){
        for(int i = 0; i < password.length(); i++){
            if(!Character.isLetterOrDigit(password.charAt(i)) && !Character.isWhitespace(password.charAt(i))){
                specialCharacter = true;
            }
        } return specialCharacter;
    }
    public static boolean isStrong(boolean strength, boolean specialCharacter, boolean isDigit, boolean isLowercase, boolean isUpperCase, boolean isCorrectLength){
            if(specialCharacter && isDigit && isLowercase && isUpperCase && isCorrectLength){
                strength = true;
                 System.out.println("Your password is strong!");
            }else{
                    if (!isCorrectLength) {
                            System.out.println("Your Password is not 8 characters long.");
                    }else if(!isLowercase){
                        System.out.println("Your Password does not contain a Lowercase character.");
                    }else if(!isUpperCase){
                        System.out.println("Your Password does not contain an uppercase character.");
                    }else if(!isDigit){
                        System.out.println("Your Password does not contain a digit.");
                    }else if(!specialCharacter){
                        System.out.println("Your Password does not contain a special character.");
                    }
            }
            return strength;
    }
}