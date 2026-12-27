package org.vadim.api.service;

public enum Command {
    ADD_TO_LIST("добавь"),
    REMOVE_FROM_LIST("удали"),
    READ_LIST("прочитай");

    private final String command;

    Command(String command) {
        this.command = command;
    }
}
