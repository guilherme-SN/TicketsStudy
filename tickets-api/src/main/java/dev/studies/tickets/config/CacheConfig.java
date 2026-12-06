package dev.studies.tickets.config;

import org.springframework.boot.cache.autoconfigure.RedisCacheManagerBuilderCustomizer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext.SerializationPair;
import tools.jackson.databind.jsontype.BasicPolymorphicTypeValidator;

import java.time.Duration;
import java.util.Map;

@EnableCaching
@Configuration
public class CacheConfig {
    public static final String EVENTS = "events";
    public static final String EVENTS_BY_ID = "events-by-id";

    @Bean
    RedisCacheManagerBuilderCustomizer caches() {
        var json = GenericJacksonJsonRedisSerializer.builder()
                .enableDefaultTyping(BasicPolymorphicTypeValidator.builder()
                        .allowIfSubType("dev.studies.tickets.")
                        .allowIfSubType("java.")
                        .build())
                .enableSpringCacheNullValueSupport()
                .build();

        var base = RedisCacheConfiguration.defaultCacheConfig()
                .computePrefixWith(cacheName -> cacheName + ":")
                .serializeValuesWith(SerializationPair.fromSerializer(json));

        return builder -> builder
                .cacheDefaults(base.entryTtl(Duration.ofMinutes(10)))
                .withInitialCacheConfigurations(Map.of(
                        EVENTS,       base.entryTtl(Duration.ofSeconds(60)),
                        EVENTS_BY_ID, base.entryTtl(Duration.ofSeconds(60))));
    }
}
