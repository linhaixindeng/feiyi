package edu.ytu.houduan.mapper;

import edu.ytu.houduan.entity.Activity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ActivityMapper {

    List<Activity> selectList(@Param("title") String title,
                              @Param("organizer") String organizer);

    Activity selectById(@Param("id") Integer id);

    int insert(@Param("activity") Activity activity);

    int update(@Param("activity") Activity activity);

    int deleteById(@Param("id") Integer id);
}
