package edu.ytu.houduan.service;

import edu.ytu.houduan.entity.ProjectApplication;
import java.util.List;

public interface ProjectApplicationService {
    List<ProjectApplication> getList(String name, Integer status);
    void add(ProjectApplication app);
    void update(ProjectApplication app);
    void delete(Integer id);
    void audit(Integer id, Integer status, String auditComment);
}
