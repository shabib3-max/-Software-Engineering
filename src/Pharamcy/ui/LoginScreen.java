/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Pharamcy.ui;

import PharamcyLogic.User;
import java.util.Scanner;

/**
 *
 * @author سندس
 */
 
public class LoginScreen {
    

 
    public User login() {

        Scanner input = new Scanner(System.in);

        System.out.println(" Login Screen");

        System.out.print("Enter Username: ");
        String username = input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();
 
        User user = new User();
        user.setName(username);
        user.setPassword(password);
 
        user.setRole("Pharmacist");

        System.out.println("Login successful");

        return user;
    }

    public User Login() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}

    
 
