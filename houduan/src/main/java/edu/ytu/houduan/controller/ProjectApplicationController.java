package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.entity.ProjectApplication;
import edu.ytu.houduan.service.ProjectApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/application")
public class ProjectApplicationController {

    @Autowired
    private ProjectApplicationService projectApplicationService;

    @GetMapping("/list")
    public Result<List<ProjectApplication>> list(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer status) {
        return Result.success(projectApplicationService.getList(name, status));
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody ProjectApplication app) {
        projectApplicationService.add(app);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody ProjectApplication app) {
        projectApplicationService.update(app);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        projectApplicationService.delete(id);
        return Result.success();
    }

    @PutMapping("/audit/{id}")
    public Result<Void> audit(@PathVariable Integer id,
                              @RequestParam Integer status,
                              @RequestParam(required = false) String auditComment) {
        projectApplicationService.audit(id, status, auditComment);
        return Result.success();
    }
}
