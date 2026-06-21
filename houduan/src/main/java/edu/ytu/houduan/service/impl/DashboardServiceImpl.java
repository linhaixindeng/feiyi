package edu.ytu.houduan.service.impl;

import edu.ytu.houduan.mapper.DashboardMapper;
import edu.ytu.houduan.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private DashboardMapper dashboardMapper;

    @Override
    public Map<String, Object> getStats() {
        Map<String, Object> map = new HashMap<>();
        map.put("heritageCount", dashboardMapper.countHeritage());
        map.put("newsCount", dashboardMapper.countNews());
        map.put("userCount", dashboardMapper.countUser());
        map.put("applicationCount", dashboardMapper.countApplication());
        map.put("categoryStats", dashboardMapper.categoryStats());
        return map;
    }
}