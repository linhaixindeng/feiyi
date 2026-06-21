package edu.ytu.houduan.service;

import edu.ytu.houduan.entity.User;

public interface UserService {
    boolean register(User user);
    String login(String username, String password);
    User getById(Integer id);
    void updateProfile(User user);
    boolean resetPassword(Integer userId, String oldPassword, String newPassword);
}
