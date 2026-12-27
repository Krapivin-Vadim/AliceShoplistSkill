package org.vadim.api.dto;

import com.fasterxml.jackson.annotation.JsonValue;

public enum RequestType {
    SimpleUtterance("SimpleUtterance"),
    ButtonPressed("ButtonPressed"),
    ShowPull("Show.Pull");

    private final String type;

    RequestType(String type){
        this.type = type;
    }

    @JsonValue
    public String getType(){
        return type;
    }

}
