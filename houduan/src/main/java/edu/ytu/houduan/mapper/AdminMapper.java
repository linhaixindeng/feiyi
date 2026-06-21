package edu.ytu.houduan.mapper;

import edu.ytu.houduan.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AdminMapper {
    Admin selectByUsername(@Param("username") String username);
}
