package org.vadim.api.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.vadim.api.dto.AliceRequestDto;
import org.vadim.api.dto.ResponseDto;
import org.vadim.common.repository.port.KeyValueRepository;


@Service
@ConditionalOnProperty(name = "app.core.type", havingValue = "key-value")
public class AliceRedisService extends AbstractKeyValueService {

    public AliceRedisService(
            @Qualifier("redisRepository") KeyValueRepository repository,
            @Value("${app.key-value.list-key}") String LIST_KEY) {
        super(repository, LIST_KEY);
    }

    @Override
    public ResponseDto addItemToList(AliceRequestDto request) {
        return super.addItemToList(request);
    }

    @Override
    public ResponseDto removeItemFromList(AliceRequestDto request) {
        return super.removeItemFromList(request);
    }
}
