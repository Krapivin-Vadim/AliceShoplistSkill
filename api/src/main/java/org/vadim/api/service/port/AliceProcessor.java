package org.vadim.api.service.port;

import org.vadim.api.dto.AliceRequestDto;
import org.vadim.api.dto.ResponseDto;

public interface AliceProcessor {
    ResponseDto processRequest(AliceRequestDto request);

    String addItemToList(String item);

    String removeItemFromList(String itemId);
}
