package com.example.smartcache.demo.service;

import com.example.smartcache.annotation.SmartCache;
import com.example.smartcache.demo.dto.User;
import org.springframework.stereotype.Service;

@Service
public class TestService {
    @SmartCache(key = "'user:'+ #id",ttl = 60)
    public String getData(Long id){
        System.out.println("执行数据库查询");
        return "hello cache";
    }

    @SmartCache(key = "'user:'+ #id",ttl = 60)
    public User getUser(Long id){
        System.out.println("执行数据库查询");
        return new User(id,"Tom");
    }

}
