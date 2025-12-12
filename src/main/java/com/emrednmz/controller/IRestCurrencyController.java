package com.emrednmz.controller;

import com.emrednmz.dto.CurrencyResponse;

public interface IRestCurrencyController {
    RootEntity<CurrencyResponse> getCurrency(String to, String base);
}
