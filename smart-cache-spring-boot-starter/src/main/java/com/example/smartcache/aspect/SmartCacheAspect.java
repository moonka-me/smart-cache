package com.example.smartcache.aspect;

import com.example.smartcache.annotation.SmartCache;
import com.example.smartcache.util.JsonUtil;
import com.example.smartcache.util.SpelKeyParser;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Aspect
@Component
public class SmartCacheAspect {
    private final StringRedisTemplate redisTemplate;

    public SmartCacheAspect(StringRedisTemplate redisTemplate) {
        this.redisTemplate=redisTemplate;
    }
    @Around("@annotation(smartCache)")
    public Object around(ProceedingJoinPoint joinPoint, SmartCache smartCache) throws Throwable{

        MethodSignature signature=(MethodSignature)joinPoint.getSignature();
        Method method=signature.getMethod();
        String key= SpelKeyParser.parse(
                smartCache.key(),
                method,
                joinPoint.getArgs()
        );
        int ttl= smartCache.ttl();
        int random=new Random().nextInt(ttl);

        Object cache=redisTemplate.opsForValue().get(key);

        if(cache!=null){
            if("NULL".equals(cache)){
                System.out.println("缓存为空值:"+key);
                return null;
            }
            System.out.println("命中缓存:"+key);
            return JsonUtil.fromJson(cache.toString(),method.getReturnType());
        }
        // 缓存未命中,加锁
        String lockKey = "lock:" + key;
        try {
            Boolean success=redisTemplate.opsForValue()
                    .setIfAbsent(lockKey, "1", 10, TimeUnit.SECONDS);
            if(Boolean.TRUE.equals(success)){
                cache=redisTemplate.opsForValue().get(key);
                if(cache!=null){
                    return JsonUtil.fromJson(cache.toString(),method.getReturnType());
                }
                System.out.println("执行数据库查询");
                Object result=joinPoint.proceed();
                if(result!=null){
                    redisTemplate.opsForValue().set(key, JsonUtil.toJson(result),ttl+random, TimeUnit.SECONDS);
                }else {
                    redisTemplate.opsForValue().set(key, "NULL",ttl+random, TimeUnit.SECONDS);
                }
                return result;
            }else{
                System.out.println("等待锁...");
                Thread.sleep(100);
                return joinPoint.proceed();
            }
        }finally {
            redisTemplate.delete(lockKey);
        }
    }

    
}
