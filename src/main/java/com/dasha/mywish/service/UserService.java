package com.dasha.mywish.service;

import com.dasha.mywish.dao.UserDao;
import com.dasha.mywish.model.User;
import com.dasha.mywish.util.PasswordHasher;



public class UserService {
    private UserDao userDao;

    public UserService(UserDao userDao){
        this.userDao = userDao;

    }
    public boolean registerUser(String email, String username, String password){
        if (userDao.findUserByEmail(email) != null){
            System.out.println("Email уже занят!");
            return false;
        }
        if (userDao.findUserByUsername(username) != null) {
            System.out.println("Username уже занят!");
            return false;
        }
        if (!isValidEmail(email)){
            System.out.println("Неверный формат email!");
            return false;
        }
        String hashedPassword = PasswordHasher.hash(password);
        User user = new User();
        user.setEmail(email);
        user.setUsername(username);
        user.setPasswordHash(hashedPassword);
        return userDao.createUser(user);
    }
    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".") && email.length() > 5;
    }
    public User findUserByEmail(String email) {
        return userDao.findUserByEmail(email);
    }
    public User findUserByUsername(String username) {
        return userDao.findUserByUsername(username);
    }
    public boolean verifyPassword(String inputPassword, String storedHash) {
        return PasswordHasher.verify(inputPassword, storedHash);
    }



}
