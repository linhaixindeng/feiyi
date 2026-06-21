package edu.ytu.houduan.service.impl;

import edu.ytu.houduan.entity.ProjectApplication;
import edu.ytu.houduan.mapper.ProjectApplicationMapper;
import edu.ytu.houduan.service.ProjectApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectApplicationServiceImpl implements ProjectApplicationService {

    @Autowired
    private ProjectApplicationMapper projectApplicationMapper;

    @Override
    public List<ProjectApplication> getList(String name, Integer status) {
        return projectApplicationMapper.selectList(name, status);
    }

    @Override
    public void add(ProjectApplication app) {
        projectApplicationMapper.insert(app);
    }

    @Override
    public void update(ProjectApplication app) {
        projectApplicationMapper.update(app);
    }

    @Override
    public void delete(Integer id) {
        projectApplicationMapper.deleteById(id);
    }

    @Override
    public void audit(Integer id, Integer status, String auditComment) {
        projectApplicationMapper.audit(id, status, auditComment);
    }
}
