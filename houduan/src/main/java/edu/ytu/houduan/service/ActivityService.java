package edu.ytu.houduan.service;

import edu.ytu.houduan.entity.Activity;

import java.util.List;

public interface ActivityService {
    List<Activity> list(String title, String organizer);
    Activity getById(Integer id);
    void add(Activity activity);
    void update(Activity activity);
    void delete(Integer id);
}
