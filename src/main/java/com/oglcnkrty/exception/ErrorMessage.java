package com.oglcnkrty.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ErrorMessage {
    private MessageType messageType;
    private String ofStatic;

    public String prepareErrorMessage() {
        StringBuilder message = new StringBuilder();
        message.append(messageType.message);

        if (ofStatic != null) {
            message.append(" : ").append(ofStatic);
        }
        return message.toString();
    }
}
