/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.security.MessageDigest;

/**
 *
 * @author DELL
 */
public class Md5 {
   public static String md5Encryption(String password){
       try{
           MessageDigest md = MessageDigest.getInstance("MD5");
           md.update(password.getBytes());
           byte[] digest = md.digest();
           StringBuilder sb = new StringBuilder();
           for(byte d : digest){
               sb.append(String.format("%02X", d));
           }
           return sb.toString();
       }
       catch(Exception e){
           return null;
       }
   } 
}
