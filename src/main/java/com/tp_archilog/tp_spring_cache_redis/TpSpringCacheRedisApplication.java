package com.tp_archilog.tp_spring_cache_redis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class TpSpringCacheRedisApplication {

    public static void main(String[] args) {
        SpringApplication.run(TpSpringCacheRedisApplication.class, args);
    }

}
