package org.vadim.api.util;


import ch.qos.logback.core.joran.sanity.Pair;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.IntStream;

public class ResponseTemplates {
    public static final String ADD_ITEM_RESPONSE_TEMPLATE = "Добавил %s в список";
    public static final String REMOVE_ITEM_RESPONSE_TEMPLATE = "Удалил %s из списка";
    public static final String PAUSE_TOKEN = "sil <[%d]>";
    public static final String READ_LIST_HEADER = "Список содержит " + PAUSE_TOKEN + "%d продуктов:\n";
    public static final String READ_ITEM_ROW = "%d) " + PAUSE_TOKEN + "%s\n";
    private static final Integer DEFAULT_DELAY = 500;

    public static String buildAddResponse(String item){
        return ADD_ITEM_RESPONSE_TEMPLATE.formatted(item);
    }

    public static String buildRemoveResponse(String item){
        return REMOVE_ITEM_RESPONSE_TEMPLATE.formatted(item);
    }

    public static String buildReadListHeader(int numItems){
        return READ_LIST_HEADER.formatted(DEFAULT_DELAY, numItems);
    }

    public static String buildReadListItemsText(List<String> items){
        return buildReadListItems(items, ResponseTemplates::buildRow);
    }

    public static String buildReadListItemsTts(List<String> items){
        return buildReadListItems(items, ResponseTemplates::buildRowTts);
    }

    private static String buildReadListItems(List<String> items, BiFunction<String, Integer, String> func){
        return String.join("",
                IntStream.range(0, items.size())
                        .mapToObj(idx -> func.apply(items.get(idx), idx))
                        .toList());
    }

    private static String buildRow(String item, int idx){
        return READ_ITEM_ROW.formatted(idx + 1, DEFAULT_DELAY, item);
    }

    private static String buildRowTts(String item, int idx){
        return READ_ITEM_ROW.formatted(idx + 1, DEFAULT_DELAY, item);
    }
}
