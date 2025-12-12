package com.emrednmz.service;

import com.emrednmz.dto.CurrencyResponse;

public interface ICurrencyService {
    CurrencyResponse getCurrency(String to, String base);
}
