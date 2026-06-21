package edu.ytu.houduan.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApplicationCategory {
    private Integer id;
    private String name;
    private String notice;        // 申报须知（富文本）
    private Integer sortOrder;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
