package edu.ytu.houduan.service.impl;

import edu.ytu.houduan.entity.Message;
import edu.ytu.houduan.mapper.MessageMapper;
import edu.ytu.houduan.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {

    @Autowired
    private MessageMapper messageMapper;

    @Override
    public List<Message> getList(String name) {
        return messageMapper.selectList(name);
    }

    @Override
    public void reply(Integer id, String reply) {
        messageMapper.reply(id, reply);
    }

    @Override
    public void delete(Integer id) {
        messageMapper.deleteById(id);
    }

    @Override
    public void add(Message message) {
        messageMapper.insert(message);
    }
}
