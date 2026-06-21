package edu.ytu.houduan.mapper;

import edu.ytu.houduan.entity.Message;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MessageMapper {
    List<Message> selectList(@Param("name") String name);

    int reply(@Param("id") Integer id, @Param("reply") String reply);

    int deleteById(@Param("id") Integer id);

    // 前台提交留言
    int insert(@Param("message") Message message);
}
