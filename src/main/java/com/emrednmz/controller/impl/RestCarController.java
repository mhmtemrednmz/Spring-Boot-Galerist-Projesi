package com.emrednmz.controller.impl;

import com.emrednmz.controller.IRestCarController;
import com.emrednmz.controller.RestBaseController;
import com.emrednmz.controller.RootEntity;
import com.emrednmz.dto.CarRequest;
import com.emrednmz.dto.CarResponse;
import com.emrednmz.service.ICarService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rest/api/car")
public class RestCarController extends RestBaseController implements IRestCarController {
    @Autowired
    private ICarService service;
    @PostMapping("save")
    @Override
    public RootEntity<CarResponse> saveCar(@Valid @RequestBody CarRequest request) {
        return ok(service.saveCar(request));
    }
}
