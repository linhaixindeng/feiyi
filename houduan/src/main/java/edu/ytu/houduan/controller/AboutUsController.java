package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.entity.AboutUs;
import edu.ytu.houduan.service.AboutUsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/about")

public class AboutUsController {
    @Autowired
    private AboutUsService aboutUsService;
    @GetMapping
    public Result<AboutUs> get() {
        return Result.success(aboutUsService.get());
    }

    @PutMapping
    public Result<Void> update(@RequestBody AboutUs aboutUs) {
        aboutUsService.update(aboutUs);
        return Result.success();
    }
}
