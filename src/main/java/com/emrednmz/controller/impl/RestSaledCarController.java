package com.emrednmz.controller.impl;

import com.emrednmz.controller.IRestSaledCarController;
import com.emrednmz.controller.RestBaseController;
import com.emrednmz.controller.RootEntity;
import com.emrednmz.dto.SaledCarRequest;
import com.emrednmz.dto.SaledCarResponse;
import com.emrednmz.service.ISaledCarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rest/api/saledCar")
public class RestSaledCarController extends RestBaseController implements IRestSaledCarController {
    @Autowired
    private ISaledCarService saledCarService;

    @PostMapping("buy")
    @Override
    public RootEntity<SaledCarResponse> buyCar(@RequestBody SaledCarRequest request) {
        return ok(saledCarService.buyCar(request));
    }
}
