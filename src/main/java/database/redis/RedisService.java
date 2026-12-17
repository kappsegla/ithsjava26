package database.redis;

import redis.clients.jedis.RedisClient;

import java.util.Optional;

public class RedisService {

    private String server = "redis://localhost:6379";

    public RedisService(String server) {
        this.server = server;
    }

    public long getCounter(String counterName) {
        try (RedisClient jedis = RedisClient.create(server)) {
            return Optional.ofNullable(jedis.get(counterName))
                    .map(Long::parseLong).orElse(0L);
        }
    }

    public long increaseCounter(String counterName) {
        try (RedisClient jedis = RedisClient.create(server)) {
            return jedis.incr(counterName);
        }
    }
}
