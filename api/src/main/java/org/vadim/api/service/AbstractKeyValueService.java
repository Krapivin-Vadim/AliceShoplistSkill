package org.vadim.api.service;

import lombok.RequiredArgsConstructor;
import org.vadim.api.dto.AliceRequestDto;
import org.vadim.api.dto.ResponseDto;
import org.vadim.api.repository.port.KeyValueRepository;
import org.vadim.api.service.port.AliceService;
import org.vadim.api.util.ResponseTemplates;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

@RequiredArgsConstructor
public class AbstractKeyValueService implements AliceService {
    protected final KeyValueRepository repository;

    protected final String LIST_KEY;

    protected final Map<Command, Function<AliceRequestDto, ResponseDto>> commandFunctionMap = Map.of(
            Command.ADD_TO_LIST, this::addItemToList,
            Command.REMOVE_FROM_LIST, this::removeItemFromList,
            Command.READ_LIST, this::readList
    );

    @Override
    public ResponseDto processRequest(AliceRequestDto request) {
        Command cmd = Command.valueOf(request.request().nlu().tokens().getFirst());
        return commandFunctionMap.get(cmd).apply(request);
    }

    public ResponseDto addItemToList(AliceRequestDto request) {
        String item = buildItemName(request);
        repository.addItem(LIST_KEY, item);
        return new ResponseDto(ResponseTemplates.buildAddResponse(item));
    }

    public ResponseDto removeItemFromList(AliceRequestDto request) {
        List<String> items = repository.readList(LIST_KEY);
        String item = buildItemName(request);
        Integer id = items.indexOf(item);
        repository.removeItemById(LIST_KEY, id);
        return new ResponseDto(ResponseTemplates.buildRemoveResponse(item));
    }

    public ResponseDto readList(AliceRequestDto request) {
        List<String> items = repository.readList(LIST_KEY);
        String header = ResponseTemplates.buildReadListHeader(items.size());
        return new ResponseDto(
                header + ResponseTemplates.buildReadListItemsText(items),
                header + ResponseTemplates.buildReadListItemsTts(items)
        );
    }

    private String buildItemName(AliceRequestDto request){
        List<String> tokens = request.request().nlu().tokens();
        return String.join(" ",
                tokens.subList(1, tokens.size()));
    }
}
