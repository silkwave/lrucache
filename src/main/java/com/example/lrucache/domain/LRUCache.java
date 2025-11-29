package com.example.lrucache.domain;

import lombok.extern.slf4j.Slf4j;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * LRU (Least Recently Used) 캐시 구현 클래스.
 * LinkedHashMap을 상속받아 구현되었습니다.
 *
 * @param <K> 키 타입
 * @param <V> 값 타입
 */
@Slf4j
public class LRUCache<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;

    /**
     * 지정된 용량으로 LRUCache를 생성합니다.
     *
     * @param capacity 캐시 용량
     */
    public LRUCache(int capacity) {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
        log.info("LRUCache가 용량 {}으로 초기화되었습니다.", capacity);
    }

    @Override
    public V put(K key, V value) {
        log.debug("캐시에 키: {}, 값: {}를 넣습니다.", key, value);
        return super.put(key, value);
    }

    @Override
    public V get(Object key) {
        log.debug("캐시에서 키: {}를 가져옵니다.", key);
        return super.get(key);
    }

    /**
     * 가장 오래된 항목을 제거할지 여부를 결정합니다.
     * 캐시 크기가 용량을 초과하면 true를 반환하여 가장 오래된 항목을 제거합니다.
     *
     * @param eldest 가장 오래된 항목
     * @return 캐시 크기가 용량을 초과하면 true, 그렇지 않으면 false
     */
    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        boolean removed = size() > capacity;
        if (removed) {
            log.debug("캐시 크기 {}가 용량 {}를 초과하여 가장 오래된 항목 {}를 제거합니다.", size(), capacity, eldest.getKey());
        }
        return removed;
    }
}