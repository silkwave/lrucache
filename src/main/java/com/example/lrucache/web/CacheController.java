package com.example.lrucache.web;

import com.example.lrucache.service.CacheService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 캐시 관련 HTTP 요청을 처리하는 컨트롤러 클래스
 */
@RestController
@RequestMapping("/api/cache")
@RequiredArgsConstructor
public class CacheController {

    private final CacheService cacheService;

    /**
     * 캐시에 데이터를 저장합니다.
     *
     * @param key   캐시 키
     * @param value 저장할 값
     */
    @PostMapping("/{key}")
    public void put(@PathVariable String key, @RequestBody Object value) {
        cacheService.saveCachedValue(key, value);
    }

    /**
     * 캐시에서 데이터를 조회합니다.
     *
     * @param key 캐시 키
     * @return 조회된 값
     */
    @GetMapping("/{key}")
    public Object get(@PathVariable String key) {
        return cacheService.getCachedValue(key);
    }

    /**
     * 캐시의 모든 데이터를 조회합니다.
     *
     * @return 캐시의 모든 데이터를 담은 Map
     */
    @GetMapping
    public Map<String, Object> getAll() {
        return cacheService.getAll();
    }
}
