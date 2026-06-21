package edu.ytu.houduan.mapper;

import edu.ytu.houduan.entity.Heritage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HeritageMapper {
    List<Heritage> selectList(
        @Param("name") String name,
        @Param("categoryId") Integer categoryId,
        @Param("inheritanceStatus") String inheritanceStatus);

    int insert(@Param("heritage") Heritage heritage);

    int update(@Param("heritage") Heritage heritage);

    int deleteById(@Param("id") Integer id);

    Heritage selectById(@Param("id") Integer id);
}
