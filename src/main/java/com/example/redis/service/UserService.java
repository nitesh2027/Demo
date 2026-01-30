package com.example.redis.service;

import com.example.redis.model.User;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;

@Service
public class UserService {

    private final HashOperations<String, Object, Object> opsForHash;

    public UserService(RedisTemplate<String, User> redisTemplate) {
        this.opsForHash = redisTemplate.opsForHash();
    }

    public String addUser(User user) {
        opsForHash.put("USERS", user.getId(), user);
        return "User Added";
    }

    public User getUser(Integer userId) {
        return (User) opsForHash.get("USERS", userId);
    }

    public Collection<User> getAllUsers() {
        Map<Object, Object> entries = opsForHash.entries("USERS");
        return entries.values().stream()
                .map(e -> (User) e)
                .toList();
    }
}
