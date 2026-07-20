/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import java.util.ArrayList;
import java.util.List;
import model.User;

/**
 *
 * @author DELL
 */
public class Repository {

    private final List<User> userList;

    public Repository() {
        this.userList = new ArrayList<>();
    }

    public void saveUser(User user) {
        this.userList.add(user);
    }

    public List<User> getAllUsers() {
        return this.userList;
    }

    public User findUserByUsername(String account) {
        for (User u : this.userList) {
            if (u.getAccount().equals(account)) {
                return u;
            }
        }
        return null;
    }

    public void changPassword(String account, String newPassword) {
        User user = findUserByUsername(account);
        if (user != null) {
            user.setPassword(newPassword);
        }
    }

}
