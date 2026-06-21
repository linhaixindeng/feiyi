package edu.ytu.houduan.service;

import edu.ytu.houduan.entity.Message;
import java.util.List;

public interface MessageService {
    List<Message> getList(String name);
    void reply(Integer id, String reply);
    void delete(Integer id);
    void add(Message message);
}
