package com.lpu.Boot2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;

import io.swagger.v3.oas.models.OpenAPI;

@SpringBootApplication
@EnableCaching
public class Boot2Application {

	public static void main(String[] args) {
		SpringApplication.run(Boot2Application.class, args);
	}
	
//	its used for simple cache memory for redis its not usable
//	@Bean
//	public CacheManager cacheManager()
//	{
//		return new ConcurrentMapCacheManager("employee");
//	}
	
	
}
