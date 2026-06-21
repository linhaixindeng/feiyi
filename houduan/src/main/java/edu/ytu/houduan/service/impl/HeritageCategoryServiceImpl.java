package edu.ytu.houduan.service.impl;

import edu.ytu.houduan.entity.HeritageCategory;
import edu.ytu.houduan.mapper.HeritageCategoryMapper;
import edu.ytu.houduan.service.HeritageCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HeritageCategoryServiceImpl implements HeritageCategoryService {

    @Autowired
    private HeritageCategoryMapper heritageCategoryMapper;

    @Override
    public List<HeritageCategory> list() {
        return heritageCategoryMapper.selectList();
    }
}
