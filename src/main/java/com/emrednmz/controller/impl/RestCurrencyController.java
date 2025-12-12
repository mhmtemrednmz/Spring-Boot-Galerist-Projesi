package com.emrednmz.controller.impl;

import com.emrednmz.controller.IRestCurrencyController;
import com.emrednmz.controller.RestBaseController;
import com.emrednmz.controller.RootEntity;
import com.emrednmz.dto.CurrencyResponse;
import com.emrednmz.service.ICurrencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rest/api/currency")
public class RestCurrencyController extends RestBaseController implements IRestCurrencyController {
    @Autowired
    private ICurrencyService currencyService;

    @GetMapping
    @Override
    public RootEntity<CurrencyResponse> getCurrency(@RequestParam String to, @RequestParam String base) {
        return ok(currencyService.getCurrency(to,base));
    }
}
