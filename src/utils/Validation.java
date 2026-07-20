/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author DELL
 */
public class Validation {
    public static boolean isValidPhone(String phone){
        return phone != null && phone.trim().matches("^[0-9]{10,11}$");
    }
    public static boolean isValidEmail(String email){
        return email != null && email.trim().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");
    }
    
    public static boolean isNotEmpty(String input, boolean space){
        if(input == null || input.trim().isEmpty()){
            return false;
        }
        
        if(!space && input.contains(" ")){
            return false;
        }
        
        return true;
    }
    
    public static Date parseDate(String dateStr){
        if(dateStr == null || dateStr.trim().isEmpty()){
            return null;
        }
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        try{
            return sdf.parse(dateStr);
        }
        catch(ParseException e){
            return null;
        }
    }
}
