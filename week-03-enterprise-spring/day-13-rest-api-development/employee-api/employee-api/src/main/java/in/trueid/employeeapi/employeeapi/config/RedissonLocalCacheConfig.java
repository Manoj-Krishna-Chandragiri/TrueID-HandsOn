package in.trueid.employeeapi.employeeapi.config;

import in.trueid.employeeapi.employeeapi.dto.AttendanceResponseDTO;
import in.trueid.employeeapi.employeeapi.dto.EmployeeResponseDTO;
import in.trueid.employeeapi.employeeapi.dto.LeaveResponseDTO;
import org.redisson.Redisson;
import org.redisson.api.RLocalCachedMap;
import org.redisson.api.RedissonClient;
import org.redisson.api.options.LocalCachedMapOptions;
import org.redisson.api.options.LocalCachedMapOptions.EvictionPolicy;
import org.redisson.api.options.LocalCachedMapOptions.SyncStrategy;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.List;

@Configuration
@ConditionalOnProperty(name = "spring.cache.type", havingValue = "redisson-local")
public class RedissonLocalCacheConfig {

    @Bean(destroyMethod = "shutdown")
    public RedissonClient redissonClient(
            @Value("${spring.data.redis.host:localhost}") String host,
            @Value("${spring.data.redis.port:6379}") int port
    ) {
        Config config=new Config();
        config.useSingleServer().setAddress("redis://"+host+":"+port);
        return Redisson.create(config);
    }

    @Bean(destroyMethod = "destroy")
    public RLocalCachedMap<Integer, EmployeeResponseDTO> employeeLocalCachedMap(RedissonClient redissonClient) {
        LocalCachedMapOptions<Integer, EmployeeResponseDTO> options=
                LocalCachedMapOptions.<Integer, EmployeeResponseDTO>name("employeesLocalCache")
                        .cacheSize(500)
                        .evictionPolicy(EvictionPolicy.LFU)
                        .timeToLive(Duration.ofMinutes(15))
                        .maxIdle(Duration.ofMinutes(5))
                        .syncStrategy(SyncStrategy.INVALIDATE);

        return redissonClient.getLocalCachedMap(options);
    }

    @Bean(destroyMethod = "destroy")
    public RLocalCachedMap<Integer, List<AttendanceResponseDTO>> attendanceLocalCachedMap(RedissonClient redissonClient) {
        LocalCachedMapOptions<Integer, List<AttendanceResponseDTO>> options=
                LocalCachedMapOptions.<Integer, List<AttendanceResponseDTO>>name("attendanceLocalCache")
                        .cacheSize(1000)
                        .evictionPolicy(EvictionPolicy.LFU)
                        .timeToLive(Duration.ofMinutes(5))
                        .maxIdle(Duration.ofMinutes(3))
                        .syncStrategy(SyncStrategy.INVALIDATE);

        return redissonClient.getLocalCachedMap(options);
    }

    @Bean(destroyMethod = "destroy")
    public RLocalCachedMap<String, List<LeaveResponseDTO>> leavesLocalCachedMap(RedissonClient redissonClient) {
        LocalCachedMapOptions<String, List<LeaveResponseDTO>> options=
                LocalCachedMapOptions.<String, List<LeaveResponseDTO>>name("leavesLocalCache")
                        .cacheSize(500)
                        .evictionPolicy(EvictionPolicy.LFU)
                        .timeToLive(Duration.ofMinutes(10))
                        .maxIdle(Duration.ofMinutes(5))
                        .syncStrategy(SyncStrategy.INVALIDATE);

        return redissonClient.getLocalCachedMap(options);
    }
}