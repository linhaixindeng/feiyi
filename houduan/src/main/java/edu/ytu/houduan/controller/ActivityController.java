package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.entity.Activity;
import edu.ytu.houduan.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/activity")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    @GetMapping("/list")
    public Result<List<Activity>> list(@RequestParam(required = false) String title,
                                       @RequestParam(required = false) String organizer) {
        return Result.success(activityService.list(title, organizer));
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody Activity activity) {
        activityService.add(activity);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody Activity activity) {
        activityService.update(activity);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        activityService.delete(id);
        return Result.success();
    }
}
