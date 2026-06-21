package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.entity.Carousel;
import edu.ytu.houduan.service.CarouselService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/carousel")
public class CarouselController {

    @Autowired
    private CarouselService carouselService;

    @GetMapping("/list")
    public Result<List<Carousel>> list(@RequestParam(required = false) String title)
    {
        List<Carousel> carousels = carouselService.list(title);
        return Result.success(carousels);
    }
    @PostMapping("/add")
    public Result<Void> add(@RequestBody Carousel carousel)
    {
        carouselService.add(carousel);
        return Result.success();
    }
    @PutMapping("/update")
    public Result<Void> update(@RequestBody Carousel carousel) {
        carouselService.update(carousel);
        return Result.success();
    }
    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        carouselService.delete(id);
        return Result.success();
    }
}
