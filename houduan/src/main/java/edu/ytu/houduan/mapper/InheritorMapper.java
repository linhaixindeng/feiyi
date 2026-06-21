package edu.ytu.houduan.mapper;

import edu.ytu.houduan.entity.Inheritor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface InheritorMapper {

    List<Inheritor> selectList(@Param("name") String name,
                               @Param("location") String location);

    Inheritor selectById(@Param("id") Integer id);

    int insert(@Param("inheritor") Inheritor inheritor);

    int update(@Param("inheritor") Inheritor inheritor);

    int deleteById(@Param("id") Integer id);
}
