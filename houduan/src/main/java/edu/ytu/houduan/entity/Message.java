package edu.ytu.houduan.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Message {
    private Integer id;
    private Integer userId;
    private String name;
    private String email;
    private String content;
    private String reply;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 非数据库字段：JOIN user 表查出来的留言用户名（匿名留言为 null）
    private String username;
}
