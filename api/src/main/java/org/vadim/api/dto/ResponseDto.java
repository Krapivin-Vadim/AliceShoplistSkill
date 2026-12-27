package org.vadim.api.dto;

public record ResponseDto(
        String text,
        String tts
) {
    public ResponseDto(String text, String tts){
        this.text = text;
        this.tts = tts;
    }

    public ResponseDto(String text) {
        this(text, text);
    }
}
