package edu.ytu.houduan.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Inheritor {
    private Integer id;
    private String name;
    private String skill;
    private String location;
    private String photo;
    private String contribution;
    private String description;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
