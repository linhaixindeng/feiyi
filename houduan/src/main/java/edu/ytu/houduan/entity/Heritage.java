package edu.ytu.houduan.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Heritage {
    private Integer id;
    private String name;
    private Integer categoryId;
    private String coverImage;
    private String summary;
    private String description;
    private String location;
    private String inheritanceStatus;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    //非数据库字段
    private String categoryName;
}