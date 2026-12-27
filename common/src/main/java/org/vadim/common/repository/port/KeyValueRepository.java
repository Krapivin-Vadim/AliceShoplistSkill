package org.vadim.common.repository.port;

import java.util.List;

public interface KeyValueRepository {
    void addItem(String listKey, String item);

    void removeItemById(String listKey, Integer id);

    void removeItemByItemName(String listKey, String item);

    List<String> readList(String listKey);
}
