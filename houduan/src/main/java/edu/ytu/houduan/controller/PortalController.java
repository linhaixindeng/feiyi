package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.entity.*;
import edu.ytu.houduan.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 前台公开接口：游客无需登录即可访问（不在 /api/admin、/api/user 下，故不被 JwtInterceptor 拦截）
 */
@RestController
@RequestMapping("/api/portal")
public class PortalController {

    @Autowired
    private CarouselService carouselService;
    @Autowired
    private HeritageService heritageService;
    @Autowired
    private HeritageCategoryService heritageCategoryService;
    @Autowired
    private NewsService newsService;
    @Autowired
    private ActivityService activityService;
    @Autowired
    private InheritorService inheritorService;
    @Autowired
    private ApplicationCategoryService applicationCategoryService;
    @Autowired
    private AboutUsService aboutUsService;
    @Autowired
    private MessageService messageService;

    // 轮播图
    @GetMapping("/carousel/list")
    public Result<List<Carousel>> carouselList() {
        return Result.success(carouselService.list(null));
    }

    // 非遗项目：列表（可按名称/类别/传承状态筛选）+ 详情
    @GetMapping("/heritage/list")
    public Result<List<Heritage>> heritageList(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) String inheritanceStatus) {
        return Result.success(heritageService.getList(name, categoryId, inheritanceStatus));
    }

    @GetMapping("/heritage/{id}")
    public Result<Heritage> heritageDetail(@PathVariable Integer id) {
        return Result.success(heritageService.getById(id));
    }

    // 非遗类别（前台筛选下拉用）
    @GetMapping("/heritageCategory/list")
    public Result<List<HeritageCategory>> heritageCategoryList() {
        return Result.success(heritageCategoryService.list());
    }

    // 新闻：列表（可按标题/类型筛选）+ 详情
    @GetMapping("/news/list")
    public Result<List<News>> newsList(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String type) {
        return Result.success(newsService.list(title, null, type));
    }

    @GetMapping("/news/{id}")
    public Result<News> newsDetail(@PathVariable Integer id) {
        return Result.success(newsService.getById(id));
    }

    // 活动：列表 + 详情
    @GetMapping("/activity/list")
    public Result<List<Activity>> activityList(@RequestParam(required = false) String title) {
        return Result.success(activityService.list(title, null));
    }

    @GetMapping("/activity/{id}")
    public Result<Activity> activityDetail(@PathVariable Integer id) {
        return Result.success(activityService.getById(id));
    }

    // 传承人：列表 + 详情
    @GetMapping("/inheritor/list")
    public Result<List<Inheritor>> inheritorList(@RequestParam(required = false) String name) {
        return Result.success(inheritorService.list(name, null));
    }

    @GetMapping("/inheritor/{id}")
    public Result<Inheritor> inheritorDetail(@PathVariable Integer id) {
        return Result.success(inheritorService.getById(id));
    }

    // 申报类别（含申报须知 notice）
    @GetMapping("/applicationCategory/list")
    public Result<List<ApplicationCategory>> applicationCategoryList() {
        return Result.success(applicationCategoryService.list(null));
    }

    // 关于我们
    @GetMapping("/about")
    public Result<AboutUs> about() {
        return Result.success(aboutUsService.get());
    }

    // 提交留言反馈（游客匿名即可，user_id 可为空）
    @PostMapping("/message/submit")
    public Result<Void> submitMessage(@RequestBody Message message) {
        messageService.add(message);
        return Result.success();
    }
}
