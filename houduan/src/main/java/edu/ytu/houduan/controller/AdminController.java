package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.dto.LoginDTO;
import edu.ytu.houduan.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public Result<String> login(@RequestBody LoginDTO loginDTO) {
        String token = adminService.login(loginDTO.getUsername(), loginDTO.getPassword());
        if (token == null) {
            return Result.error(500, "用户名或密码错误");
        }
        return Result.success(token);
    }
}
