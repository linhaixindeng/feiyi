package edu.ytu.houduan.service;

import edu.ytu.houduan.entity.News;

import java.util.List;

public interface NewsService {
    List<News> list(String title, String publisher, String type);
    News getById(Integer id);
    void add(News news);
    void update(News news);
    void delete(Integer id);
    void toggleFocus(Integer id, Integer isFocus);
}
