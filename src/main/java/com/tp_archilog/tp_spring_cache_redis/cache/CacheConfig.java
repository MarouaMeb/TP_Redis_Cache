package com.tp_archilog.tp_spring_cache_redis.cache;


import org.springframework.cache.annotation.EnableCaching;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;


import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;

import java.time.Duration;

@Configuration
@EnableCaching
public class CacheConfig {

    @Bean
    public RedisConnectionFactory redisConnectionFactory() {
        System.out.println("🔗 Connexion à Redis sur localhost:6379");
        return new LettuceConnectionFactory("localhost", 6379);
    }

    @Bean
    public RedisCacheManager cacheManager(RedisConnectionFactory connectionFactory) {

        RedisCacheConfiguration defaults = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(5))  // TTL de 5 minutes
                .disableCachingNullValues();      // Ne pas cacher les valeurs null

        return RedisCacheManager.builder(connectionFactory)
                .cacheDefaults(defaults)
                .build();
    }
}

//@Configuration
//@EnableCaching
//public class CacheConfig {
//
//    @Bean
//    public RedisConnectionFactory redisConnectionFactory() {
//        return new LettuceConnectionFactory("localhost", 6379);
//    }
//
//    @Bean
//    public RedisCacheManager cacheManager(RedisConnectionFactory redisConnectionFactory) {
//        return RedisCacheManager.builder(redisConnectionFactory).build();
//    }
//}




//@Configuration  // 1. Marque cette classe comme une classe de configuration Spring
//@EnableCaching  // 2. Active le support des annotations de cache (@Cacheable, @CacheEvict, etc.)
//public class CacheConfig {
//
//    @Bean  // 3. Déclare un bean Spring de type CacheManager
//    public CacheManager cacheManager() {
//        // 4. Crée un gestionnaire de cache basé sur ConcurrentHashMap
//        ConcurrentMapCacheManager cacheManager = new ConcurrentMapCacheManager();
//
//        // 5. Définit les noms des caches qui seront utilisés dans l'application
//        cacheManager.setCacheNames(java.util.List.of("users"));
//
//        return cacheManager;  // 6. Retourne le gestionnaire de cache configuré
//    }
//}
