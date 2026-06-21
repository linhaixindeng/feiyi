package edu.ytu.houduan.service.impl;

import edu.ytu.houduan.entity.User;
import edu.ytu.houduan.mapper.UserMapper;
import edu.ytu.houduan.service.UserService;
import edu.ytu.houduan.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public boolean register(User user) {
        if (userMapper.selectByUsername(user.getUsername()) != null) {
            return false;
        }
        String encoded = encoder.encode(user.getPassword());
        user.setPassword(encoded);
        userMapper.insert(user);
        return true;
    }

    @Override
    public String login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user != null && encoder.matches(password, user.getPassword())) {
            return JwtUtil.generateToken(user.getId(), user.getUsername());
        }
        return null;
    }
    @Override
    public User getById(Integer id) {
        return userMapper.selectById(id);
    }

    @Override
    public void updateProfile(User user) {
        userMapper.update(user);
    }

    @Override
    public boolean resetPassword(Integer userId, String oldPassword, String newPassword) {
        User user = userMapper.selectById(userId);
        if (!encoder.matches(oldPassword, user.getPassword())) {
            return false;
        }
        String encoded = encoder.encode(newPassword);
        userMapper.updatePassword(userId, encoded);
        return true;
    }
}
