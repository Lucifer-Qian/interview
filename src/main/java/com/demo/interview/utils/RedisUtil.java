package com.demo.interview.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * @Description: 类描述
 * @date: 2025/10/25 6:58
 * @author: Rocky Qian
 * @since JDK 1.8
 **/

@Component
public class RedisUtil {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    // ==================== String ====================
    public void set(String key, String value, long timeoutSeconds) {
        stringRedisTemplate.opsForValue().set(key, value, timeoutSeconds, TimeUnit.SECONDS);
    }

    public String get(String key) {
        return stringRedisTemplate.opsForValue().get(key);
    }

    public Boolean expire(String key, long timeoutSeconds) {
        return stringRedisTemplate.expire(key, timeoutSeconds, TimeUnit.SECONDS);
    }

    public Boolean delete(String key) {
        return stringRedisTemplate.delete(key);
    }

    // ==================== Hash ====================
    public void hset(String key, String field, Object value) {
        redisTemplate.opsForHash().put(key, field, value);
    }

    public Object hget(String key, String field) {
        return redisTemplate.opsForHash().get(key, field);
    }

    public Map<Object, Object> hgetAll(String key) {
        return redisTemplate.opsForHash().entries(key);
    }

    public Boolean hdel(String key, Object... fields) {
        return redisTemplate.opsForHash().delete(key, fields) > 0;
    }

    // ==================== List ====================
    public void lpush(String key, Object value) {
        redisTemplate.opsForList().leftPush(key, value);
    }

    public void rpush(String key, Object value) {
        redisTemplate.opsForList().rightPush(key, value);
    }

    public List<Object> lrange(String key, long start, long end) {
        return redisTemplate.opsForList().range(key, start, end);
    }

    public Object lpop(String key) {
        return redisTemplate.opsForList().leftPop(key);
    }

    public Object rpop(String key) {
        return redisTemplate.opsForList().rightPop(key);
    }

    // ==================== Set ====================
    public void sadd(String key, Object... values) {
        redisTemplate.opsForSet().add(key, values);
    }

    public Set<Object> smembers(String key) {
        return redisTemplate.opsForSet().members(key);
    }

    public Boolean sismember(String key, Object value) {
        return redisTemplate.opsForSet().isMember(key, value);
    }

    public Boolean srem(String key, Object... values) {
        return redisTemplate.opsForSet().remove(key, values) > 0;
    }

    // ==================== Sorted Set ====================
    public void zadd(String key, Object value, double score) {
        redisTemplate.opsForZSet().add(key, value, score);
    }

    public Long zrank(String key, Object value) {
        return redisTemplate.opsForZSet().rank(key, value); // 升序
    }

    public Long zrevrank(String key, Object value) {
        return redisTemplate.opsForZSet().reverseRank(key, value); // 降序
    }

    public Set<Object> zrange(String key, long start, long end) {
        return redisTemplate.opsForZSet().range(key, start, end);
    }

    public Set<Object> zrevrange(String key, long start, long end) {
        return redisTemplate.opsForZSet().reverseRange(key, start, end);
    }

    public Double zscore(String key, Object value) {
        return redisTemplate.opsForZSet().score(key, value);
    }

    public Boolean zrem(String key, Object... values) {
        return redisTemplate.opsForZSet().remove(key, values) > 0;
    }

    public Long zcard(String key) {
        return redisTemplate.opsForZSet().zCard(key);
    }
}
