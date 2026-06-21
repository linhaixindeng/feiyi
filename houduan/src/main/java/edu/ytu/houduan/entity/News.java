package edu.ytu.houduan.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class News {
    private Integer id;
    private String title;
    private String summary;
    private String content;
    private String coverImage;
    private String publisher;
    private String type;
    private Integer isFocus;       // 是否焦点新闻（0-否，1-是）
    private Integer viewCount;     // 浏览次数
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
