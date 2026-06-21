package edu.ytu.houduan.service.impl;

import edu.ytu.houduan.entity.Carousel;
import edu.ytu.houduan.mapper.CarouselMapper;
import edu.ytu.houduan.service.CarouselService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CarouselServiceImpl implements CarouselService {

    @Autowired
    private CarouselMapper carouselMapper;

    @Override
    public List<Carousel> list(String title) {
        return carouselMapper.selectList(title);
    }

    @Override
    public void add(Carousel carousel) {
        carouselMapper.insert(carousel);
    }
    @Override
    public void update(Carousel carousel) {
        carouselMapper.update(carousel);
    }
    @Override
    public void delete(Integer id) {
        carouselMapper.deleteById(id);
    }
}