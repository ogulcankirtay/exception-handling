package com.oglcnkrty.exception;

import lombok.Getter;

@Getter
public enum MessageType {
    No_Record_Exists("1001", "Kayıt Bulunamadı"),
    General_Exception("9999", "Genel bir hata oluştu");

    final String code;
    final String message;


    MessageType(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
