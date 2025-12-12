package com.emrednmz.dto;

import java.util.List;

public class CurrencyResponse {

    private boolean success;
    private Result result;

    // Getter ve Setter metotları
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public Result getResult() {
        return result;
    }

    public void setResult(Result result) {
        this.result = result;
    }

}

