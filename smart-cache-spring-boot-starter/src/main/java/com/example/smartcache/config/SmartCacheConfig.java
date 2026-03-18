package com.example.smartcache.config;

import com.example.smartcache.aspect.SmartCacheAspect;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;
@Configuration
public class SmartCacheConfig {
    @Bean
    public SmartCacheAspect smartCacheAspect(StringRedisTemplate redisTemplate){
        return new SmartCacheAspect(redisTemplate);
    }
}
