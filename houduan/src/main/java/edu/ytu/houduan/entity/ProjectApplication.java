package edu.ytu.houduan.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProjectApplication {
    private Integer id;
    private Integer userId;
    private Integer categoryId;
    private String name;
    private String summary;
    private String description;
    private String pedigree;
    private String inheritorInfo;
    private String contact;
    private Integer status;
    private String auditComment;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String username;
    private String categoryName;
}
