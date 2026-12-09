package database.redis;

import redis.clients.jedis.RedisClient;

//Run in docker with
//docker run -p 6379:6379 --name redis -d redis

public class Main {
    static void main() {
        long count = 0;

        try (RedisClient jedis = RedisClient.create("redis://localhost:6379")) {
            count = getCount(count, jedis);
            count = getCount(count, jedis);
            count = getCount(count, jedis);

            long startTime = System.currentTimeMillis();
            count = getCount(count, jedis);
            long stopTime = System.currentTimeMillis();
            System.out.println(count + " incr calls took " + (stopTime - startTime) + " ms. ("+ (stopTime - startTime) / 10000.0 + ")");
        }
    }

    private static long getCount(long count, RedisClient jedis) {
        for (int i = 0; i < 10000; i++) {
            count = jedis.incr("counter");
        }
        return count;
    }
}
