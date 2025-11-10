package com.oglcnkrty.controller;

import com.oglcnkrty.model.RootEntity;

public abstract class RestBaseController {

    public <T> RootEntity<T> ok(T data) {
        return RootEntity.ok(data);
    }

    public <T> RootEntity<T> error(String errorMessage) {
        return RootEntity.error(errorMessage);
    }
}
