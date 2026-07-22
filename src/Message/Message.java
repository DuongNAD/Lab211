/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Message;

/**
 *
 * @author DELL
 */
public class Message {
    // Menu Messages
    public static final String MENU_TITLE = "====== LOGIN Program ======";
    public static final String MENU_ADD_USER = "1. Add User";
    public static final String MENU_LOGIN = "2. Login";
    public static final String MENU_EXIT = "3. Exit";
    public static final String PROMPT_CHOICE = "Please choice one option: ";
    
    // Prompt Messages
    public static final String PROMPT_ACCOUNT= "Enter account: ";
    public static final String PROMPT_PASSWORD = "Enter Password: ";
    public static final String PROMPT_NAME = "Enter Name: ";
    public static final String PROMPT_PHONE = "Enter Phone: ";
    public static final String PROMPT_EMAIL = "Enter Email: ";
    public static final String PROMPT_ADDRESS = "Enter Address: ";
    public static final String PROMPT_DOB = "Enter Date of Birth (dd/MM/yyyy): ";
    
    // Error Validation Messages
    public static final String ERR_ACCOUNT_EMPTY = "Account cannot be empty or contain spaces.";
    public static final String ERR_ACCOUNT_EXIST = "Account already exists.";
    public static final String ERR_PASSWORD_EMPTY = "Password cannot be empty or contain spaces.";
    public static final String ERR_NAME_EMPTY = "Name cannot be empty.";
    public static final String ERR_ADDRESS = "Adress cannot be empty.";
    public static final String ERR_PHONE_INVALID = "Phone number must be 10 or 11 digits.";
    public static final String ERR_EMAIL_INVALID = "Invalid email format.";
    public static final String ERR_DATE_INVALID = "Invalid date format. Please try again.";
    public static final String ERR_HASH_PASSWORD = "Error hashing password.";
    public static final String ERR_LOGIN_EMPTY = "Username and Password cannot be empty.";
    public static final String ERR_LOGIN_FAILED = "Invalid username or password.";
    public static final String ERR_INVALID_CHOICE = "Invalid choice. Please try again.";
    public static final String ERR_ACCOUNT_LOCKED = "Account is locked due to too many failed attempts. Please try again after ";
    public static final String MSG_SUGGEST_ACCOUNT = "Here are some available accounts you can use:";
    
    // Success / Info Messages
    public static final String MSG_REGISTER_SUCCESS = "Registration successful!";
    public static final String MSG_CHANGE_PASSWORD = "Change password success!";
    public static final String MSG_LOGIN_SUCCESS = "Hi ";
    public static final String ASK_CHANG_PASSWORD = " , do you want change password now? Y/N:";
    public static final String ASK_CHOICE_CHANG_PASSWORD = "Please choose Y or N: ";
    public static final String MSG_EXITING = "Exiting program";
    
    public static final String ENTER_OLD_PASSWORD = "Old password: ";
    public static final String ENTER_NEW_PASSWORD = "new password: ";
    public static final String ENTER_RENEW_PASSWORD = "renew password: ";
}
