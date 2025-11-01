package com.qianye.drools.cache;

public interface CacheClient {
    void set(String key, Object value);

    <T> T get(String key,Class<T> tClass);

    /**
     * 分布式锁
     * @param key
     * @param value
     * @param expireTime 过期时间 单位毫秒
     */
    boolean lock(String key,String value,Long expireTime);
}
