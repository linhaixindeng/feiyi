package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.entity.Inheritor;
import edu.ytu.houduan.service.InheritorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/inheritor")
public class InheritorController {

    @Autowired
    private InheritorService inheritorService;

    @GetMapping("/list")
    public Result<List<Inheritor>> list(@RequestParam(required = false) String name,
                                        @RequestParam(required = false) String location) {
        return Result.success(inheritorService.list(name, location));
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody Inheritor inheritor) {
        inheritorService.add(inheritor);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody Inheritor inheritor) {
        inheritorService.update(inheritor);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        inheritorService.delete(id);
        return Result.success();
    }
}
