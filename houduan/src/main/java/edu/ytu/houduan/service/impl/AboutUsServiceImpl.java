package edu.ytu.houduan.service.impl;

import edu.ytu.houduan.entity.AboutUs;
import edu.ytu.houduan.mapper.AboutUsMapper;
import edu.ytu.houduan.service.AboutUsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AboutUsServiceImpl implements AboutUsService {
    @Autowired
    private AboutUsMapper aboutUsMapper;
    @Override
    public void update(AboutUs aboutUs) {
        aboutUsMapper.update(aboutUs);
    }

    @Override
    public AboutUs get() {
        return aboutUsMapper.get();
    }
}
