/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import Message.Message;
import dto.RequestDTO;
import dto.ResponseDTO;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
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
    private final Map<String, Integer> failedAttempts = new HashMap<>();
    private final Map<String, Date> lockUntil = new HashMap<>();

    public Service(Repository repository) {
        this.repository = repository;
    }

    public ResponseDTO register(RequestDTO requestDTO) {
        if (!Validation.isNotEmpty(requestDTO.getAccount(), false)) {
            return new ResponseDTO(false, Message.ERR_ACCOUNT_EMPTY);
        }

        if (repository.findUserByUsername(requestDTO.getAccount()) != null) {
            String suggestions = String.join(", ", Validation.suggestAvailableAccounts(requestDTO.getAccount(), repository, 3));
            return new ResponseDTO(false, Message.ERR_ACCOUNT_EXIST + " " + Message.MSG_SUGGEST_ACCOUNT + " " + suggestions);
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

    private static final int LOCK_START_ATTEMPT = 4;
    private static final long LOCK_STEP_MINUTES = 5;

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

        String account = user.getAccount();
        Date now = new Date();
        Date accountLockUntil = lockUntil.get(account);
        if (accountLockUntil != null && accountLockUntil.after(now)) {
            long remainMinutes = (long) Math.ceil((accountLockUntil.getTime() - now.getTime()) / 60000.0);
            return new ResponseDTO(false, Message.ERR_ACCOUNT_LOCKED + remainMinutes + " minute(s).");
        }

        String md5Password = Md5.md5Encryption(requestDTO.getPassword());
        if (md5Password != null && md5Password.equals(user.getPassword())) {
            failedAttempts.remove(account);
            lockUntil.remove(account);
            ResponseDTO response = new ResponseDTO(true, Message.MSG_LOGIN_SUCCESS + user.getAccount());
            response.setUser(user);
            return response;
        }
        else{
            int attempts = failedAttempts.getOrDefault(account, 0) + 1;
            failedAttempts.put(account, attempts);
            if (attempts >= LOCK_START_ATTEMPT) {
                long lockMinutes = LOCK_STEP_MINUTES * (attempts - LOCK_START_ATTEMPT + 1);
                lockUntil.put(account, new Date(now.getTime() + lockMinutes * 60_000L));
                return new ResponseDTO(false, Message.ERR_ACCOUNT_LOCKED + lockMinutes + " minute(s).");
            }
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
