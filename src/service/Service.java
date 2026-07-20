/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import Message.Message;
import dto.RequestDTO;
import dto.ResponseDTO;
import model.User;
import repository.Repository;

import utils.Md5;
import utils.Validation;

/**
 *
 * @author DELL
 */
public class Service {

    public final Repository repository;

    public Service(Repository repository) {
        this.repository = repository;
    }

    public ResponseDTO register(RequestDTO requestDTO) {
        if (!Validation.isNotEmpty(requestDTO.getAccount(), false)) {
            return new ResponseDTO(false, Message.ERR_ACCOUNT_EMPTY);
        }

        if (repository.findUserByUsername(requestDTO.getAccount()) != null) {
            return new ResponseDTO(false, Message.ERR_ACCOUNT_EXIST);
        }

        if (!Validation.isNotEmpty(requestDTO.getPassword(), false)) {
            return new ResponseDTO(false, Message.ERR_PASSWORD_EMPTY);
        }

        if (!Validation.isNotEmpty(requestDTO.getName(), true)) {
            return new ResponseDTO(false, Message.ERR_NAME_EMPTY);
        }

        if (!Validation.isNotEmpty(requestDTO.getAddress(), true)) {
            return new ResponseDTO(false, Message.ERR_ADDRESS);
        }

        if (!Validation.isValidPhone(requestDTO.getPhone())) {
            return new ResponseDTO(false, Message.ERR_PHONE_INVALID);
        }
        if (!Validation.isValidEmail(requestDTO.getEmail())) {
            return new ResponseDTO(false, Message.ERR_EMAIL_INVALID);
        }

        if (requestDTO.getDateOfBirth() == null) {
            return new ResponseDTO(false, Message.ERR_DATE_INVALID);
        }

        String md5Password = Md5.md5Encryption(requestDTO.getPassword());
        if (md5Password == null) {
            return new ResponseDTO(false, Message.ERR_HASH_PASSWORD);

        }

        User user = new User(requestDTO.getAccount(), md5Password, requestDTO.getName(), requestDTO.getPhone(), requestDTO.getEmail(), requestDTO.getAddress(), requestDTO.getDateOfBirth());
        repository.saveUser(user);
        return new ResponseDTO(true, Message.MSG_REGISTER_SUCCESS);
    }

    public ResponseDTO login(RequestDTO requestDTO) {
        if (!Validation.isNotEmpty(requestDTO.getAccount(), false)) {
            return new ResponseDTO(false, Message.ERR_ACCOUNT_EMPTY);
        }
        
        if (!Validation.isNotEmpty(requestDTO.getPassword(), false)) {
            return new ResponseDTO(false, Message.ERR_PASSWORD_EMPTY);
        }
        User user = repository.findUserByUsername(requestDTO.getAccount());
        if (user == null) {
            return new ResponseDTO(false, Message.ERR_LOGIN_FAILED);
        }
        String md5Password = Md5.md5Encryption(requestDTO.getPassword());
        if (md5Password != null && md5Password.equals(user.getPassword())) {
            ResponseDTO response = new ResponseDTO(true, Message.MSG_LOGIN_SUCCESS + user.getAccount());
            response.setUser(user);
            return response;
        }
        else{
            return new ResponseDTO(false, Message.ERR_LOGIN_FAILED);
        }
        
    }
    
    public ResponseDTO changePassword(RequestDTO requestDTO) {

        if (!Validation.isNotEmpty(requestDTO.getNewPass(), true)) {
            return new ResponseDTO(false, Message.ERR_PASSWORD_EMPTY);
        }
        
        User user = repository.findUserByUsername(requestDTO.getAccount());
        if (user == null) {
            return new ResponseDTO(false, Message.ERR_LOGIN_FAILED);
        }
        
        String oldMd5Password = Md5.md5Encryption(requestDTO.getOldPass());
        if (oldMd5Password == null || !oldMd5Password.equals(user.getPassword())) {
            return new ResponseDTO(false, Message.ERR_LOGIN_FAILED);
        }

        String md5Password = Md5.md5Encryption(requestDTO.getNewPass());
        if (md5Password == null) {
            return new ResponseDTO(false, Message.ERR_HASH_PASSWORD);

        }
        repository.changPassword(requestDTO.getAccount(), md5Password);
        return new ResponseDTO(true, Message.MSG_CHANGE_PASSWORD);
        
    }
}
