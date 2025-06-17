package com.seg.callMaterial.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

/**
 * Redis 的一些配置
 *
 * @className: RedisConfig
 * @author: LiuXiping
 * @date: 2022-12-12 09:41
 */

@Configuration
public class RedisConfig {


    /**
     * 配置RedisTemplate的序列化方式
     */
    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(factory);
        
        // 使用GenericJackson2JsonRedisSerializer，更安全且自动处理类型信息
        GenericJackson2JsonRedisSerializer genericJackson2JsonRedisSerializer = new GenericJackson2JsonRedisSerializer();
        StringRedisSerializer stringRedisSerializer = new StringRedisSerializer();

        // key采用String的序列化方式
        template.setKeySerializer(stringRedisSerializer);
        // hash的key也采用String的序列化方式
        template.setHashKeySerializer(stringRedisSerializer);
        // value序列化方式采用GenericJackson2JsonRedisSerializer
        template.setValueSerializer(genericJackson2JsonRedisSerializer);
        // hash的value序列化方式采用GenericJackson2JsonRedisSerializer
        template.setHashValueSerializer(genericJackson2JsonRedisSerializer);
        template.afterPropertiesSet();
        return template;
    }


    /**
     * 	配置RedisTemplate的序列化方式
     @Bean public RedisTemplate redisTemplate(RedisConnectionFactory factory) {
     RedisTemplate redisTemplate = new RedisTemplate();
     redisTemplate.setConnectionFactory(factory);
     // 指定key的序列化方式：string
     redisTemplate.setKeySerializer(RedisSerializer.string());
     // 指定value的序列化方式：json
     redisTemplate.setValueSerializer(RedisSerializer.json());
     return redisTemplate;
     }
     */


    /**
     * 配置Redis缓存注解的value序列化方式
     */
    @Bean
    public RedisCacheConfiguration redisCacheConfiguration() {
        RedisCacheConfiguration configuration = RedisCacheConfiguration.defaultCacheConfig();
        configuration = configuration.serializeValuesWith(
                RedisSerializationContext.SerializationPair.fromSerializer(RedisSerializer.json())
        );
        return configuration;
    }


}
