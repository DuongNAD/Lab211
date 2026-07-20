/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import Message.Message;
import dto.RequestDTO;
import dto.ResponseDTO;
import model.User;
import service.Service;
import view.View;


/**
 *
 * @author DELL
 */
public class Controller {
    private final View view;
    private final Service service;

    public Controller(View view, Service service) {
        this.view = view;
        this.service = service;
    }

    public void run() {
        while (true) {
            int choice = view.displayMainMenu();
            switch (choice) {
                case 1:
                    execRegister();
                    break;
                case 2:
                    execLogin();
                    break;  
                case 3:
                    view.displayMessage(Message.MSG_EXITING);
                    return;
                default:
                    view.displayMessage(Message.ERR_INVALID_CHOICE);
            }
        }
    }

    private void execRegister() {
        RequestDTO dto = view.collectRegisterInfo();
        ResponseDTO response = service.register(dto);
        view.displayMessage(response.getMessage());
    }

    private void execLogin() {
        RequestDTO requestDTO = view.collectLoginInfo();
        ResponseDTO responseDTO = service.login(requestDTO);
        view.displayMessage(responseDTO.getMessage());
        if(responseDTO.isIsSuccess() && responseDTO.getUser() != null){
            execChangePassword(responseDTO.getUser());
        }
    }
    
    private void execChangePassword(User user){
        boolean choice = view.askChangPassword(user.getName());
        if(choice){
            RequestDTO changeRequest = view.changPassword(user.getAccount());
            ResponseDTO changeResponse = service.changePassword(changeRequest);
            view.displayMessage(changeResponse.getMessage());
        }
    }
}
