package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.entity.ApplicationCategory;
import edu.ytu.houduan.service.ApplicationCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/category")
public class ApplicationCategoryController {

    @Autowired
    private ApplicationCategoryService applicationCategoryService;

    @GetMapping("/list")
    public Result<List<ApplicationCategory>> list(@RequestParam(required = false) String name) {
        return Result.success(applicationCategoryService.list(name));
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody ApplicationCategory category) {
        applicationCategoryService.add(category);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody ApplicationCategory category) {
        applicationCategoryService.update(category);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        applicationCategoryService.delete(id);
        return Result.success();
    }
}
