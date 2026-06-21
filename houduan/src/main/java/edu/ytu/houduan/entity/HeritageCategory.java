package edu.ytu.houduan.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class HeritageCategory {
    private Integer id;
    private String name;
    private Integer sortOrder;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
