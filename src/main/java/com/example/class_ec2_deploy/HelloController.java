package com.example.class_ec2_deploy;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private final StringRedisTemplate stringRedisTemplate;

    public HelloController(StringRedisTemplate stringRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;
    }

    @GetMapping("/")
    public String hello(){
        long count = stringRedisTemplate.opsForValue().increment("visits");
        return "안녕 반가워 - 방문횟수 :" + count;
    }

    @GetMapping("/hi")
    public String hi() {
        return "Hi ~ 반가워";
    }
}
