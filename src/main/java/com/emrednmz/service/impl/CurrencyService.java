package com.emrednmz.service.impl;

import com.emrednmz.dto.CurrencyResponse;
import com.emrednmz.exception.BaseException;
import com.emrednmz.exception.ErrorMessage;
import com.emrednmz.exception.MessageType;
import com.emrednmz.service.ICurrencyService;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class CurrencyService implements ICurrencyService {
    @Override
    public CurrencyResponse getCurrency(String to, String base) {
        String baseUrl = "https://api.collectapi.com/economy/exchange?int=10&";
        String endPoint = baseUrl + "to=" + to + "&base=" + base;

        HttpHeaders headers = new HttpHeaders();
        headers.set("authorization", "apikey 6z9n7SuR4Hkzc7AMlrhKjH:2Y3finXaZnhK14pfGIFmrw");
        headers.set("Content-Type", "application/json");

        HttpEntity<?> httpEntity = new HttpEntity<>(headers);
        RestTemplate restTemplate = new RestTemplate();

        try {
            ResponseEntity<CurrencyResponse> response = restTemplate.exchange(
                    endPoint,
                    HttpMethod.GET,
                    httpEntity,
                    new ParameterizedTypeReference<>() {}
            );

            if (response.getBody() == null || !response.getBody().isSuccess()) {
                throw new BaseException(new ErrorMessage(MessageType.CURRENCY_RATES_IS_OCCURED, "Yanıt boş veya başarısız!"));
            }

            return response.getBody();
        } catch (Exception e) {
            e.printStackTrace(); // Hata detaylarını görmek için log
            throw new BaseException(new ErrorMessage(MessageType.CURRENCY_RATES_IS_OCCURED, "hata2: " + e.getMessage()));
        }
    }

}

