/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import dto.RequestDTO;
import java.util.Date;
import java.util.Scanner;
import Message.Message;
import utils.Validation;

/**
 *
 * @author DELL
 */
public class View {
    private final Scanner scanner;

    public View() {
        this.scanner = new Scanner(System.in);
    }

    public void displayMessage(String msg) {
        System.out.println(msg);
    }

    public int displayMainMenu() {
        System.out.println(Message.MENU_TITLE);
        System.out.println(Message.MENU_ADD_USER);
        System.out.println(Message.MENU_LOGIN);
        System.out.println(Message.MENU_EXIT);
        System.out.print(Message.PROMPT_CHOICE);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public RequestDTO collectLoginInfo() {
        String account;
        while (true) {            
            System.out.println(Message.PROMPT_ACCOUNT);
            account = scanner.nextLine().trim();
            if(Validation.isNotEmpty(account, false)){
                break;
            }
            System.out.println(Message.ERR_ACCOUNT_EMPTY);
        }
        
        String password;
        while (true) {            
            System.out.println(Message.PROMPT_PASSWORD);
            password = scanner.nextLine().trim();
            if(Validation.isNotEmpty(password, false)){
                break;
            }
            System.out.println(Message.ERR_PASSWORD_EMPTY);   
        }
        return new RequestDTO(account, password);
    }

    public RequestDTO collectRegisterInfo() {
        String account;
        while (true) {            
            System.out.println(Message.PROMPT_ACCOUNT);
            account = scanner.nextLine().trim();
            if(Validation.isNotEmpty(account, false)){
                break;
            }
            System.out.println(Message.ERR_ACCOUNT_EMPTY);
        }
        
        String password;
        while (true) {            
            System.out.println(Message.PROMPT_PASSWORD);
            password = scanner.nextLine().trim();
            if(Validation.isNotEmpty(password, false)){
                break;
            }
            System.out.println(Message.ERR_PASSWORD_EMPTY);   
        }
        
        String name;
        while (true) {            
            System.out.println(Message.PROMPT_NAME);
            name = scanner.nextLine().trim();
            if(Validation.isNotEmpty(name, true)){
                break;
            }
            System.out.println(Message.ERR_NAME_EMPTY);   
        }
        
        String address;
        while (true) {            
            System.out.println(Message.PROMPT_ADDRESS);
            address = scanner.nextLine().trim();
            if(Validation.isNotEmpty(address, true)){
                break;
            }
            System.out.println(Message.ERR_ADDRESS);   
        }
        
        String phone;
        while (true) {            
            System.out.println(Message.PROMPT_PHONE);
            phone = scanner.nextLine().trim();
            if(Validation.isValidPhone(phone)){
                break;
            }
            System.out.println(Message.ERR_PHONE_INVALID);   
        }
        
        String email;
        while (true) {            
            System.out.println(Message.PROMPT_EMAIL);
            email = scanner.nextLine().trim();
            if(Validation.isValidEmail(email)){
                break;
            }
            System.out.println(Message.ERR_EMAIL_INVALID);   
        }
        
        Date dob = null;
        while (dob == null) {
            System.out.print(Message.PROMPT_DOB);
            String dobStr = scanner.nextLine().trim();
            dob = Validation.parseDate(dobStr);
            if (dob == null) {
                System.out.println(Message.ERR_DATE_INVALID);
            }
        }

        return new RequestDTO(account, password, name, phone, email, address, dob);
    }
    
    public boolean askChangPassword(String name){
        while (true) {            
            System.out.println(Message.MSG_LOGIN_SUCCESS + " "+ name + Message.ASK_CHANG_PASSWORD);
            String choice = scanner.nextLine();
            if(choice.equalsIgnoreCase("Y")){
                return true;
            }
            else if (choice.equalsIgnoreCase("N")){
                return false;
            }
            System.out.println(Message.ASK_CHOICE_CHANG_PASSWORD);
        }
    }
    
    public RequestDTO changPassword(String account){
        System.out.print(Message.ENTER_OLD_PASSWORD);
        String oldPass = scanner.nextLine();
        
        String newPass;
        String renewPass;
        
        while(true){
            System.out.print(Message.ENTER_NEW_PASSWORD);
            newPass = scanner.nextLine();
            System.out.print(Message.ENTER_RENEW_PASSWORD);
            renewPass = scanner.nextLine();
            
            if(newPass.equals(renewPass)){
                break;
            }
            System.out.println("New password and renew password do not match. Please try again.");
        }
        
        return new RequestDTO(account, oldPass, newPass);
    }
}
