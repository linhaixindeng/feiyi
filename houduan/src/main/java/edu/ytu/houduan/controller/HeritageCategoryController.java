package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.entity.HeritageCategory;
import edu.ytu.houduan.service.HeritageCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/heritageCategory")
public class HeritageCategoryController {

    @Autowired
    private HeritageCategoryService heritageCategoryService;

    @GetMapping("/list")
    public Result<List<HeritageCategory>> list() {
        return Result.success(heritageCategoryService.list());
    }
}
