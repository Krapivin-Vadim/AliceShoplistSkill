package org.vadim.api.repository.port;

import java.util.List;

public interface KeyValueRepository {
    void addItem(String listKey, String item);

    void removeItemById(String listKey, Integer id);

    List<String> readList(String listKey);
}
