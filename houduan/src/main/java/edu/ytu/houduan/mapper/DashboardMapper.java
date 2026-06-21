package edu.ytu.houduan.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface DashboardMapper {
    Long countHeritage();
    Long countNews();
    Long countUser();
    Long countApplication();
    List<Map<String, Object>> categoryStats();
}
