package edu.ytu.houduan.mapper;

import edu.ytu.houduan.entity.ApplicationCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ApplicationCategoryMapper {

    List<ApplicationCategory> selectList(@Param("name") String name);

    int insert(@Param("category") ApplicationCategory category);

    int update(@Param("category") ApplicationCategory category);

    int deleteById(@Param("id") Integer id);
}
