package edu.ytu.houduan.mapper;

import edu.ytu.houduan.entity.AboutUs;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AboutUsMapper {
    AboutUs get();
    int update(@Param("aboutUs") AboutUs aboutUs);
}
