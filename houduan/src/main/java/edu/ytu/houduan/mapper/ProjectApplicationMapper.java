package edu.ytu.houduan.mapper;

import edu.ytu.houduan.entity.ProjectApplication;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ProjectApplicationMapper {
    List<ProjectApplication> selectList(
            @Param("name") String name,
            @Param("status") Integer status);

    int insert(@Param("app") ProjectApplication app);

    int update(@Param("app") ProjectApplication app);

    int deleteById(@Param("id") Integer id);

    int audit(@Param("id") Integer id,
              @Param("status") Integer status,
              @Param("auditComment") String auditComment);
}
