package com.emrednmz.controller.impl;

import com.emrednmz.controller.IRestGalleristController;
import com.emrednmz.controller.RestBaseController;
import com.emrednmz.controller.RootEntity;
import com.emrednmz.dto.GalleristRequest;
import com.emrednmz.dto.GalleristResponse;
import com.emrednmz.service.IGalleristService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rest/api/gallerist")
public class RestGalleristController extends RestBaseController implements IRestGalleristController {
    @Autowired
    private IGalleristService galleristService;
    @PostMapping("save")
    @Override
    public RootEntity<GalleristResponse> saveGallerist(@Valid @RequestBody GalleristRequest request) {
        return ok(galleristService.saveGallerist(request));
    }
}
