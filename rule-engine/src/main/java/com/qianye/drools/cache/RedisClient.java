package com.qianye.drools.cache;

//@Service
public class RedisClient implements CacheClient{
    @Override
    public void set(String key, Object value) {

    }

    @Override
    public <T> T get(String key, Class<T> tClass) {
        return null;
    }

    @Override
    public boolean lock(String key, String value, Long expireTime) {
        return false;
    }
}
