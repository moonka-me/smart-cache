package com.example.smartcache.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SmartCache {
    //缓存
    String key();
    //过期时间
    int ttl() default 60;
}
