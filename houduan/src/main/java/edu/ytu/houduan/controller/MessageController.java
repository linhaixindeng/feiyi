package edu.ytu.houduan.controller;

import edu.ytu.houduan.common.Result;
import edu.ytu.houduan.entity.Message;
import edu.ytu.houduan.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/message")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @GetMapping("/list")
    public Result<List<Message>> list(@RequestParam(required = false) String name) {
        return Result.success(messageService.getList(name));
    }

    @PutMapping("/reply/{id}")
    public Result<Void> reply(@PathVariable Integer id, @RequestParam String reply) {
        messageService.reply(id, reply);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        messageService.delete(id);
        return Result.success();
    }
}
