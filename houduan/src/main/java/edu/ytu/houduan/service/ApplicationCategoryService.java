package edu.ytu.houduan.service;

import edu.ytu.houduan.entity.ApplicationCategory;

import java.util.List;

public interface ApplicationCategoryService {
    List<ApplicationCategory> list(String name);
    void add(ApplicationCategory category);
    void update(ApplicationCategory category);
    void delete(Integer id);
}
