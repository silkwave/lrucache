package com.example.lrucache.config;

import com.example.lrucache.domain.LRUCache;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * LRU 캐시 설정을 위한 클래스
 */
@Configuration
public class LruCacheConfig {

    /**
     * LRUCache 빈을 생성합니다.
     *
     * @return LRUCache 인스턴스
     */
    @Bean
    public LRUCache<String, Object> lruCache() {
        // 기본 용량 100으로 설정
        return new LRUCache<>(100);
    }
}
