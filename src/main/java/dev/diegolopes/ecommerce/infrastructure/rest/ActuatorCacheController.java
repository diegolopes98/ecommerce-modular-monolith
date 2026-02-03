package dev.diegolopes.ecommerce.infrastructure.rest;

import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/actuator/cache")
public class ActuatorCacheController {

    private final CacheManager cacheManager;

    public ActuatorCacheController(CacheManager cacheManager) {
        this.cacheManager = cacheManager;
    }

    @GetMapping
    public Map<String, Object> getCache() {
        var stats = new HashMap<String, Object>();
        for (String name : cacheManager.getCacheNames()) {
            var cache = cacheManager.getCache(name);
            if (cache instanceof CaffeineCache caffeineCache) {
                var cacheStats = caffeineCache.getNativeCache().stats();
                stats.put(name, Map.of(
                        "hitRate", cacheStats.hitRate(),
                        "evictionCount", cacheStats.evictionCount(),
                        "size", caffeineCache.getNativeCache().estimatedSize()
                ));
            }
        }
        return stats;
    }
}
