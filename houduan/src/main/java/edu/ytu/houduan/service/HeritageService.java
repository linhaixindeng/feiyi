package edu.ytu.houduan.service;

import edu.ytu.houduan.entity.Heritage;
import java.util.List;

public interface HeritageService {
    List<Heritage> getList(String name, Integer categoryId, String inheritanceStatus);
    void add(Heritage heritage);
    void update(Heritage heritage);
    void delete(Integer id);
    Heritage getById(Integer id);
}
