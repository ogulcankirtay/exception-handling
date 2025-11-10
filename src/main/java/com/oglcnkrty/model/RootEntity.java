package com.oglcnkrty.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RootEntity<T> {

    private boolean result;

    private String Errormessage;

    private T data;


    static public <T> RootEntity<T> ok(T data) {
        RootEntity<T> response = new RootEntity<T>();
        response.setResult(true);
        response.setData(data);
        response.setErrormessage(null);
        return response;
    }

    static public <T> RootEntity<T> error(String errormessage) {
        RootEntity<T> response = new RootEntity<>();
        response.setResult(false);
        response.setErrormessage(errormessage);
        response.setData(null);
        return response;
    }
}
