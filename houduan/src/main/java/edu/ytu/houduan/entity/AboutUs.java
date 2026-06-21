package edu.ytu.houduan.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AboutUs {
    private Integer id;
    private String introduction;
    private String mission;
    private String vision;
    private String values;
    private String contactInfo;
    private String address;
    private String phone;
    private String email;
    private LocalDateTime updateTime;
}
