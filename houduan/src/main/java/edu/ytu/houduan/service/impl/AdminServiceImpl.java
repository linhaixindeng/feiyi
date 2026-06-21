package edu.ytu.houduan.service.impl;
import edu.ytu.houduan.entity.Admin;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import edu.ytu.houduan.util.JwtUtil;
import edu.ytu.houduan.mapper.AdminMapper;
import edu.ytu.houduan.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public String login(String username, String password)
    {
        Admin admin = adminMapper.selectByUsername(username);
        if (admin != null && encoder.matches(password, admin.getPassword())) {
            return JwtUtil.generateToken(admin.getId(), admin.getUsername());
        }
        return null;
    }
}
