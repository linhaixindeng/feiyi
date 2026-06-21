package edu.ytu.houduan.mapper;

import edu.ytu.houduan.entity.Carousel;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CarouselMapper {
    List<Carousel> selectList(
            @Param("title") String title
    );
    int insert(
            @Param("carousel") Carousel carousel
    );
    int update(@Param("carousel") Carousel carousel);
    int deleteById(@Param("id") Integer id);
}
