package com.songxinyu.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.util.List;
import cn.hutool.core.io.IoUtil;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import com.songxinyu.pojo.User;

import java.util.ArrayList;

@RestController
public class UserController {
    @RequestMapping("/list")
    public List<User> list() throws Exception{
        //加载并读取user.txt
        InputStream in = this.getClass().getClassLoader().getResourceAsStream("user.txt");
        ArrayList<String> lines = IoUtil.readLines(in,StandardCharsets.UTF_8,new ArrayList<>());
        //
        List<User> userList=lines.stream().map(line -> {
            String[] split = line.split(",");
            Integer id = Integer.parseInt(split[0]);
            String username = split[1];
            String password = split[2];
            String name = split[3];
            Integer age = Integer.parseInt(split[4]);
            LocalDateTime updataTime = LocalDateTime.parse(split[5],DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            return new User(id,username,password,name,age,updataTime);


        }).toList();

        //返回
        return userList;


    }
}
