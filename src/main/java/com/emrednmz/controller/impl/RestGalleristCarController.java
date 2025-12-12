package com.emrednmz.controller.impl;

import com.emrednmz.controller.IRestGalleristCarController;
import com.emrednmz.controller.RestBaseController;
import com.emrednmz.controller.RootEntity;
import com.emrednmz.dto.GalleristCarRequest;
import com.emrednmz.dto.GalleristCarResponse;
import com.emrednmz.service.IGalleristCarService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rest/api/galleristcar")
public class RestGalleristCarController extends RestBaseController implements IRestGalleristCarController {
    @Autowired
    private IGalleristCarService galleristCarService;

    @PostMapping("save")
    @Override
    public RootEntity<GalleristCarResponse> saveGalleristCar(@Valid @RequestBody GalleristCarRequest request) {
        return ok(galleristCarService.saveGalleristCar(request));
    }
}
