package com.oglcnkrty.handler;

import lombok.Data;

@Data
public class ApiError<E> {

    private Integer StatusCode;
    private Exception<E> exception;
}
