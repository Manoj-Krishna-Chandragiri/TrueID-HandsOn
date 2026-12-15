package in.trueid.employeeapi.employeeapi.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
@EnableCaching
@ConditionalOnProperty(name = "spring.cache.type",havingValue = "caffeine")
public class CaffeineCacheConfig {
    @Bean
    public CacheManager cacheManager(){
        CaffeineCacheManager cacheManager=new CaffeineCacheManager("employees","attendance","leaves");
        cacheManager.setCaffeine(
                Caffeine.newBuilder().maximumSize(500).expireAfterWrite(Duration.ofMinutes(10)).recordStats()
        );
        return cacheManager;
    }
}
