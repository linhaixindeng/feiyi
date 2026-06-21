package edu.ytu.houduan.service.impl;

import edu.ytu.houduan.entity.Heritage;
import edu.ytu.houduan.mapper.HeritageMapper;
import edu.ytu.houduan.service.HeritageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HeritageServiceImpl implements HeritageService {
    @Autowired
    private HeritageMapper heritageMapper;

    @Override
    public List<Heritage> getList(String name, Integer categoryId, String inheritanceStatus) {
        return heritageMapper.selectList(name, categoryId, inheritanceStatus);
    }

    @Override
    public void add(Heritage heritage) {
        heritageMapper.insert(heritage);
    }

    @Override
    public void update(Heritage heritage) {
        heritageMapper.update(heritage);
    }

    @Override
    public void delete(Integer id) {
        heritageMapper.deleteById(id);
    }

    @Override
    public Heritage getById(Integer id) {
        return heritageMapper.selectById(id);
    }
}
