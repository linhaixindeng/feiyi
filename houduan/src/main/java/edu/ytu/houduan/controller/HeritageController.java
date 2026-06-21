package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.entity.Heritage;
import edu.ytu.houduan.service.HeritageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/heritage")
public class HeritageController {
    @Autowired
    private HeritageService heritageService;
    @GetMapping("/list")
    public Result<List<Heritage>> list(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) String inheritanceStatus) {
        return Result.success(heritageService.getList(name, categoryId, inheritanceStatus));
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody Heritage heritage) {
        heritageService.add(heritage);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody Heritage heritage) {
        heritageService.update(heritage);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        heritageService.delete(id);
        return Result.success();
    }
}
