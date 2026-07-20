/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import model.User;

/**
 *
 * @author DELL
 */
public class ResponseDTO {
    private boolean isSuccess;
    private String message;
    private User user;
    
    public ResponseDTO(boolean isSuccess, String message) {
        this.isSuccess = isSuccess;
        this.message = message;
    }

    public boolean isIsSuccess() {
        return isSuccess;
    }

    public String getMessage() {
        return message;
    }

    public User getUser() {
        return user;
    }
    
     public void setUser(User user) {
        this.user = user;
    }
      
}
