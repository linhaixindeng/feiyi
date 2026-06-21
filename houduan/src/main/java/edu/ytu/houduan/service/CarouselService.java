package edu.ytu.houduan.service;

import edu.ytu.houduan.entity.Carousel;
import java.util.List;

public interface CarouselService {
    List<Carousel> list(String title);
    void add(Carousel carousel);
    void update(Carousel carousel);
    void delete(Integer id);
}
