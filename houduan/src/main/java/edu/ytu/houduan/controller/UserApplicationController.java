package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.entity.ProjectApplication;
import edu.ytu.houduan.service.ProjectApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户端项目申报：需登录（/api/user/** 受 JwtInterceptor 保护），user_id 取自 token
 */
@RestController
@RequestMapping("/api/user/application")
public class UserApplicationController {

    @Autowired
    private ProjectApplicationService projectApplicationService;

    @PostMapping("/submit")
    public Result<Void> submit(@RequestBody ProjectApplication app,
                               @RequestAttribute("userId") Integer userId) {
        app.setUserId(userId);   // 申报人 = 当前登录用户，不信任前端传的
        projectApplicationService.add(app);
        return Result.success();
    }
}
