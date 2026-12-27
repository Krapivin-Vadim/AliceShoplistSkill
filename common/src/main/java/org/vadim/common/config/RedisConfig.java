package org.vadim.common.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import redis.clients.jedis.DefaultJedisClientConfig;
import redis.clients.jedis.HostAndPort;
import redis.clients.jedis.RedisClient;

@Configuration
public class RedisConfig {

    private static final String HOST_AND_PORT_FMT = "%s:%s";
    private final HostAndPort hostAndPort;
    private final String password;

    public RedisConfig(
            @Value("${redis.host}") String host,
            @Value("${redis.port}") String port,
            @Value("${redis.password}") String password
    ){
        hostAndPort = HostAndPort.from(HOST_AND_PORT_FMT.formatted(host, port));
        this.password = password;
    }

    @Bean
    public RedisClient getRedisClient(){
        return RedisClient.builder()
                .hostAndPort(hostAndPort)
                .clientConfig(
                        DefaultJedisClientConfig.builder()
                                .password(password)
                                .build()).build();
    }
}
