package org.vadim.api.service.port;

import org.vadim.api.dto.AliceRequestDto;
import org.vadim.api.dto.ResponseDto;

public interface AliceService {
    ResponseDto processRequest(AliceRequestDto request);
}
