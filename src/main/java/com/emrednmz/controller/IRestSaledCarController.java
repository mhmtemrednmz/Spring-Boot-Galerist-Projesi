package com.emrednmz.controller;

import com.emrednmz.controller.RootEntity;
import com.emrednmz.dto.SaledCarRequest;
import com.emrednmz.dto.SaledCarResponse;

public interface IRestSaledCarController {
    RootEntity<SaledCarResponse> buyCar(SaledCarRequest request);
}
