package com.qianye.drools.cache;

import lombok.Data;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
@Primary
@Slf4j
public class LocalCache implements CacheClient {
    Map<String, Object> hashMap = new ConcurrentHashMap<>(16);
    Map<String, LockInfo> lockMap = new ConcurrentHashMap<>(16);

    @Override
    public void set(String key, Object value) {
        log.info("set cache, key:{},value:{}", key, value);
        this.hashMap.put(key, value);
    }

    @Override
    public <T> T get(String key, Class<T> tClass) {
        T object = (T) this.hashMap.get(key);
        log.info("get cache, key:{},value:{}", key, object);
        return object;
    }

    @Override
    public boolean lock(String key, String value, Long expireTime) {
        if (lockMap.get(key) != null) {
            return false;
        }
        LockInfo lockInfo = new LockInfo().setKey(key).setValue(value)
                .setExpireTime(expireTime + System.currentTimeMillis());
        lockMap.put(key, lockInfo);
        return true;
    }

    /**
     * 每500ms 执行一次过期检查
     */
    @Scheduled(fixedRate = 500)
    public void expirePollTimer() {
        Set<String> expiredKeys = lockMap.keySet().stream().filter(
                key -> System.currentTimeMillis() > lockMap.get(key).getExpireTime()
        ).collect(Collectors.toSet());
        log.info("find key expired, keys:{}",expiredKeys);
        lockMap.keySet().removeAll(expiredKeys);
    }

    @Accessors(chain = true)
    @Data
    private static class LockInfo {
        private String key;
        private String value;
        private Long expireTime;
    }
}
