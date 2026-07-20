/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import java.util.Date;

/**
 *
 * @author DELL
 */
public class RequestDTO {
    
    private String account;
    private String password;
    private String name;
    private String phone;
    private String email;
    private String address;
    private Date dateOfBirth;
    
    private String oldPass;
    private String newPass;

    public RequestDTO(String account, String oldPass, String newPass) {
        this.account = account;
        this.oldPass = oldPass;
        this.newPass = newPass;
    }
    
    
    public RequestDTO(String account, String password) {
        this.account = account;
        this.password = password;
    }
    
    public RequestDTO(String account, String password, String name, String phone,String email, String address, Date dateOfBirth) {
        this.account = account;
        this.password = password;
        this.name = name;
        this.phone = phone;
        this.email=email;
        this.address = address;
        this.dateOfBirth = dateOfBirth;
    }

    public String getAccount() {
        return account;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }
    public String getEmail(){
        return email;
    }

    public String getOldPass() {
        return oldPass;
    }

    public String getNewPass() {
        return newPass;
    }
    
    
}
