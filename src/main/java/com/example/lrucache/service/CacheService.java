package com.example.lrucache.service;

import com.example.lrucache.domain.LRUCache;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 캐시 관련 비즈니스 로직을 처리하는 서비스 클래스
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CacheService {

    private final LRUCache<String, Object> localLruCache;

    /**
     * 키에 해당하는 캐시된 값을 가져옵니다.
     *
     * @param key 캐시 키
     * @return 캐시된 값
     */
    public Object getCachedValue(String key) {
        log.debug("키 '{}'에 대한 캐시된 값을 가져오려고 시도합니다.", key);
        Object value = localLruCache.get(key);
        if (value != null) {
            log.debug("키 '{}'에 대한 캐시된 값을 찾았습니다.", key);
        } else {
            log.debug("키 '{}'에 대한 캐시된 값을 찾을 수 없습니다.", key);
        }
        return value;
    }

    /**
     * 키와 값을 캐시에 저장합니다.
     *
     * @param key   캐시 키
     * @param value 저장할 값
     */
    public void saveCachedValue(String key, Object value) {
        log.debug("키 '{}'에 대한 값을 저장합니다.", key);
        localLruCache.put(key, value);
        log.debug("키 '{}'에 대한 값이 저장되었습니다.", key);
    }

    /**
     * 캐시의 모든 항목을 가져옵니다.
     *
     * @return 캐시의 모든 항목을 담은 Map
     */
    public Map<String, Object> getAll() {
        log.debug("캐시의 모든 항목을 가져옵니다.");
        return localLruCache;
    }
}
