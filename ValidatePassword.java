/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package validatepassword;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class ValidatePassword {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String password;
        int  passwordLength;
        final int NUM_SPECIAL_CHARACTER=1;
        int whitespaceCount= 0;
        
        Scanner tm= new Scanner(System.in);
        
        System.out.print("Please enter password: ");
        password= tm.nextLine();
        passwordLength= password.length();
       
        
        for (int i = 0; i < passwordLength; i++) {
            char ch= password.charAt(i);
            if (ch== '!'||ch== '~'||ch=='`'||ch=='#'||ch=='$'||ch=='%'||ch=='^'||ch=='*'||ch=='('||ch==')'||ch=='-'||ch=='_'
                    ||ch=='='||ch=='+'||ch=='['||ch==']'||ch=='{'||ch=='}'||ch==';'||ch==':'||ch=='"'||ch=='<'||ch=='>'
                    ||ch==','||ch=='.'||ch=='|'||ch=='\\'||ch=='/'||ch=='?'||ch==' ') {
                whitespaceCount++;
            }
        }
        if (whitespaceCount>= NUM_SPECIAL_CHARACTER) {
            System.out.println("Password Accepted");
        }
        else{
            System.out.println("Password must contain at least one special character");
        }
    }
    
}
