package edu.ytu.houduan.service.impl;

import edu.ytu.houduan.entity.ApplicationCategory;
import edu.ytu.houduan.mapper.ApplicationCategoryMapper;
import edu.ytu.houduan.service.ApplicationCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationCategoryServiceImpl implements ApplicationCategoryService {

    @Autowired
    private ApplicationCategoryMapper applicationCategoryMapper;

    @Override
    public List<ApplicationCategory> list(String name) {
        return applicationCategoryMapper.selectList(name);
    }

    @Override
    public void add(ApplicationCategory category) {
        applicationCategoryMapper.insert(category);
    }

    @Override
    public void update(ApplicationCategory category) {
        applicationCategoryMapper.update(category);
    }

    @Override
    public void delete(Integer id) {
        applicationCategoryMapper.deleteById(id);
    }
}
