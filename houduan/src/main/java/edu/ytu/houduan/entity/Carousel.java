package edu.ytu.houduan.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Carousel {
    private Integer id;
    private String imageUrl;
    private String title;
    private String description;
    private Integer sortOrder;
    private String linkUrl;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
