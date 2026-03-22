# 🚀 SmartCache

> 基于 Spring Boot Starter 的轻量级缓存框架，支持注解驱动缓存、分布式缓存优化及多级缓存架构。

---

## 📖 项目简介

SmartCache 是一个基于 Spring Boot Starter 实现的缓存框架，通过自定义注解 + AOP 实现方法级缓存。

项目支持：

- 注解驱动缓存（类似 Spring Cache）
- SpEL 动态 Key 解析
- Redis 分布式缓存
- JSON 对象缓存
- 多级缓存（Caffeine + Redis）
- 缓存三大问题解决（穿透 / 击穿 / 雪崩）

---

## ✨ 核心特性

- 🔥 基于 AOP 实现缓存逻辑解耦
- 🔑 支持 SpEL 表达式动态生成缓存 Key
- ⚡ 集成 Redis 实现高性能缓存
- 🧠 使用 Jackson 实现对象序列化
- 🛡 防缓存穿透（缓存空值）
- 🔒 防缓存击穿（分布式锁 + 双重检查）
- ❄️ 防缓存雪崩（随机 TTL）
- 🚀 多级缓存架构（Caffeine + Redis）
- 📦 Starter 自动配置（开箱即用）

---

## 🧩 技术栈

- Spring Boot
- Redis
- Caffeine
- Jackson
- AOP
- SpEL

---

## 🚀 快速开始

1.引入依赖

```xml
<dependency>
    <groupId>com.example</groupId>
    <artifactId>smart-cache-spring-boot-starter</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```
2.配置redis
```yml
spring:
  redis:
    host: localhost
    port: 6379
```
3.使用缓存注解
```java
@SmartCache(key = "'user:' + #id", ttl = 60)
public User getUser(Long id) {
    return userMapper.selectById(id);
}
```
---
##工作原理
```
请求
 ↓
AOP拦截
 ↓
解析Key（SpEL）
 ↓
查询本地缓存（Caffeine）
 ↓
查询Redis
 ↓
命中返回
 ↓
未命中 → 加锁 → 查询数据库
 ↓
写入Redis + 本地缓存
```
