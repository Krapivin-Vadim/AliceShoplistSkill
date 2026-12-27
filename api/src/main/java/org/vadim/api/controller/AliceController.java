package org.vadim.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.vadim.api.dto.AliceRequestDto;
import org.vadim.api.dto.AliceResponseDto;
import org.vadim.api.dto.ResponseDto;
import org.vadim.api.service.port.AliceProcessor;

@RestController
@RequestMapping("/alice")
public class AliceController {
    AliceProcessor processor;

    public ResponseEntity<AliceResponseDto> processRequest(AliceRequestDto request){
        ResponseDto response = processor.processRequest(request);
        AliceResponseDto aliceResponse = new AliceResponseDto(response);
        return ResponseEntity.ok(aliceResponse);
    }
}
