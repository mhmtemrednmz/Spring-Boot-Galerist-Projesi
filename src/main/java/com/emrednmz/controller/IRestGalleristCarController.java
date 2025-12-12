package com.emrednmz.controller;

import com.emrednmz.dto.GalleristCarRequest;
import com.emrednmz.dto.GalleristCarResponse;

public interface IRestGalleristCarController {
    RootEntity<GalleristCarResponse> saveGalleristCar(GalleristCarRequest request);
}
