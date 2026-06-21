package edu.ytu.houduan.mapper;

import edu.ytu.houduan.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {

    List<User> selectList(@Param("username") String username);

    User selectById(@Param("id") Integer id);

    User selectByUsername(@Param("username") String username);

    int insert(@Param("user") User user);

    int update(@Param("user") User user);

    int deleteById(@Param("id") Integer id);

    int updatePassword(@Param("id") Integer id, @Param("password") String password);
}
