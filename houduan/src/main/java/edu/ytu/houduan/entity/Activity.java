package edu.ytu.houduan.entity;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Activity {
    private Integer id;
    private String title;
    private LocalDate date;        // 活动日期，对应数据库 DATE 类型
    private String time;           // 活动时间，如 "09:00-17:00"
    private String location;
    private String organizer;
    private String contact;
    private String details;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
