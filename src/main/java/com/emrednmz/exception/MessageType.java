package com.emrednmz.exception;

public enum MessageType {
    NO_RECORD_EXIST("1004","Kayıt Bulunamadı!"),
    TOKEN_EXPIRED("1005", "Token Süresi Dolmuştur"),
    NOT_FOUND_USERNAME("1006", "Username bulunamadı!"),
    USERNAME_OR_PASSWORD_INVALİD("1007","Kullanıcı adı ve şifre hatalı"),
    NOT_FOUND_REFRESHTOKEN("1008", "Refreshtoken bulunamadı"),
    EXPIRED_REFRESHTOKEN("1009","Refreshtoken süresi bitmiştir"),
    NOT_FOUND_ADDRESS("1010", "Adres bulunamadı"),
    NOT_FOUND_ACCOUNT("1011","Hesap bulunamadı"),

    NOT_FOUND_GALLERIST("1012", "Galerici bulunamdı"),
    NOT_FOUND_CAR("1013","Araba bulunamadı"),
    NOT_FOUND_CUSTOMER("1014", "Müşteri bulunamadı"),
    CURRENCY_RATES_IS_OCCURED("1015","Kur servisinde hata"),

    GENERAL_EXCEPTION("9999","Genel Bir Hata Oluştu");

    private String code;
    private String message;

    MessageType(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
