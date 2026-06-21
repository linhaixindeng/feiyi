package edu.ytu.houduan.service.impl;

import edu.ytu.houduan.entity.Activity;
import edu.ytu.houduan.mapper.ActivityMapper;
import edu.ytu.houduan.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityServiceImpl implements ActivityService {

    @Autowired
    private ActivityMapper activityMapper;

    @Override
    public List<Activity> list(String title, String organizer) {
        return activityMapper.selectList(title, organizer);
    }

    @Override
    public Activity getById(Integer id) {
        return activityMapper.selectById(id);
    }

    @Override
    public void add(Activity activity) {
        activityMapper.insert(activity);
    }

    @Override
    public void update(Activity activity) {
        activityMapper.update(activity);
    }

    @Override
    public void delete(Integer id) {
        activityMapper.deleteById(id);
    }
}
