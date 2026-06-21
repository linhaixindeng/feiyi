package edu.ytu.houduan.service.impl;

import edu.ytu.houduan.entity.News;
import edu.ytu.houduan.mapper.NewsMapper;
import edu.ytu.houduan.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NewsServiceImpl implements NewsService {

    @Autowired
    private NewsMapper newsMapper;

    @Override
    public List<News> list(String title, String publisher, String type) {
        return newsMapper.selectList(title, publisher, type);
    }

    @Override
    public News getById(Integer id) {
        return newsMapper.selectById(id);
    }

    @Override
    public void add(News news) {
        newsMapper.insert(news);
    }

    @Override
    public void update(News news) {
        newsMapper.update(news);
    }

    @Override
    public void delete(Integer id) {
        newsMapper.deleteById(id);
    }

    @Override
    public void toggleFocus(Integer id, Integer isFocus) {
        newsMapper.updateFocus(id, isFocus);
    }
}
