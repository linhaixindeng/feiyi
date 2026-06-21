package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.dto.LoginDTO;
import edu.ytu.houduan.entity.User;
import edu.ytu.houduan.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/register")
    public Result<Void> register(@RequestBody User user) {
        boolean ok = userService.register(user);
        if (!ok) {
            return Result.error(500, "用户名已存在");
        }
        return Result.success();
    }

    @PostMapping("/login")
    public Result<String> login(@RequestBody LoginDTO loginDTO) {
        String token = userService.login(loginDTO.getUsername(), loginDTO.getPassword());
        if (token == null) {
            return Result.error(500, "用户名或密码错误");
        }
        return Result.success(token);
    }
    @GetMapping("/profile")
    public Result<User> profile(@RequestAttribute("userId") Integer userId) {
        User user = userService.getById(userId);
        user.setPassword(null);   // 安全：别把密码（密文）返回给前端
        return Result.success(user);
    }

    @PutMapping("/profile")
    public Result<Void> updateProfile(@RequestBody User user,
                                      @RequestAttribute("userId") Integer userId) {
        user.setId(userId);          // 关键：用 token 的 id 覆盖，只能改自己
        userService.updateProfile(user);
        return Result.success();
    }

    @PutMapping("/password")
    public Result<Void> resetPassword(@RequestParam String oldPassword,
                                      @RequestParam String newPassword,
                                      @RequestAttribute("userId") Integer userId) {
        boolean ok = userService.resetPassword(userId, oldPassword, newPassword);
        if (!ok) {
            return Result.error(500, "旧密码错误");
        }
        return Result.success();
    }
}
