package org.vadim.common.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.vadim.common.repository.port.KeyValueRepository;
import redis.clients.jedis.RedisClient;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RedisRepository implements KeyValueRepository {

    private final RedisClient redisClient;
    private static final String COUNTER_POSTFIX = "_COUNTER";

    @Override
    public void addItem(String listKey, String item) {
        String counterKey = buildCounterKey(listKey);
        redisClient.incr(counterKey);
        String key = redisClient.get(counterKey);
        redisClient.hset(listKey, key, item);
    }

    @Override
    public void removeItemById(String listKey, Integer id) {
        redisClient.hdel(listKey, String.valueOf(id));
        long size = redisClient.hlen(listKey);
        if (size == 0) redisClient.set(buildCounterKey(listKey), "0");
    }

    @Override
    public void removeItemByItemName(String listKey, String item) {
        Map<String, String> snapshot = redisClient.hgetAll(listKey);
        Optional<Map.Entry<String, String>> optItem = snapshot.entrySet().stream()
                .filter(e -> e.getValue().equals(item))
                .findFirst();
        if (optItem.isEmpty()) return;
        Map.Entry<String, String> entryItem = optItem.get();
        redisClient.hdel(listKey, entryItem.getKey());
    }

    @Override
    public List<String> readList(String listKey) {
        return redisClient.hgetAll(listKey)
                .values().stream()
                .toList();
    }

    private String buildCounterKey(String listKey){
        return listKey + COUNTER_POSTFIX;
    }
}
