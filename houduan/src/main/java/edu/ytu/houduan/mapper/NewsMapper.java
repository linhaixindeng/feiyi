package edu.ytu.houduan.mapper;

import edu.ytu.houduan.entity.News;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface NewsMapper {

    List<News> selectList(@Param("title") String title,
                          @Param("publisher") String publisher,
                          @Param("type") String type);

    News selectById(@Param("id") Integer id);

    int insert(@Param("news") News news);

    int update(@Param("news") News news);

    int deleteById(@Param("id") Integer id);

    // 只更新焦点状态这一个字段
    int updateFocus(@Param("id") Integer id, @Param("isFocus") Integer isFocus);
}
