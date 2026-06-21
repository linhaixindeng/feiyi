package edu.ytu.houduan.service;

import edu.ytu.houduan.entity.Inheritor;

import java.util.List;

public interface InheritorService {
    List<Inheritor> list(String name, String location);
    Inheritor getById(Integer id);
    void add(Inheritor inheritor);
    void update(Inheritor inheritor);
    void delete(Integer id);
}
