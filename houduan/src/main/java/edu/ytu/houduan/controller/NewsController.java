package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.entity.News;
import edu.ytu.houduan.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/news")
public class NewsController {

    @Autowired
    private NewsService newsService;

    @GetMapping("/list")
    public Result<List<News>> list(@RequestParam(required = false) String title,
                                   @RequestParam(required = false) String publisher,
                                   @RequestParam(required = false) String type) {
        return Result.success(newsService.list(title, publisher, type));
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody News news) {
        newsService.add(news);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody News news) {
        newsService.update(news);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        newsService.delete(id);
        return Result.success();
    }

    @PutMapping("/toggle-focus")
    public Result<Void> toggleFocus(@RequestBody News news) {
        newsService.toggleFocus(news.getId(), news.getIsFocus());
        return Result.success();
    }
}
