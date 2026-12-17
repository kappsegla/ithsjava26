package database.redis;

import com.redis.testcontainers.RedisContainer;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Testcontainers
class RedisServiceTest {

    @Container
    private static final RedisContainer redis = new RedisContainer(
            "redis:latest");

    @Container
    private static final MongoDBContainer mongoDBContainer = new MongoDBContainer(
            "mongo:latest");

    @BeforeAll
    static void setup() {
        //Insert test data here
    }

    @Test
    void test1() {
        RedisService service = new RedisService(redis.getRedisURI());

        var value = service.getCounter("demo");
        assertEquals(0, value);
    }

    @Test
    void test2() {
        RedisService service = new RedisService(redis.getRedisURI());

        var value = service.increaseCounter("demo");
        value = service.increaseCounter("demo");
        assertEquals(2, value);
    }


}
