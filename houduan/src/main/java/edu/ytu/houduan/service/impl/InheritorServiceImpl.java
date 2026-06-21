package edu.ytu.houduan.service.impl;

import edu.ytu.houduan.entity.Inheritor;
import edu.ytu.houduan.mapper.InheritorMapper;
import edu.ytu.houduan.service.InheritorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InheritorServiceImpl implements InheritorService {

    @Autowired
    private InheritorMapper inheritorMapper;

    @Override
    public List<Inheritor> list(String name, String location) {
        return inheritorMapper.selectList(name, location);
    }

    @Override
    public Inheritor getById(Integer id) {
        return inheritorMapper.selectById(id);
    }

    @Override
    public void add(Inheritor inheritor) {
        inheritorMapper.insert(inheritor);
    }

    @Override
    public void update(Inheritor inheritor) {
        inheritorMapper.update(inheritor);
    }

    @Override
    public void delete(Integer id) {
        inheritorMapper.deleteById(id);
    }
}
