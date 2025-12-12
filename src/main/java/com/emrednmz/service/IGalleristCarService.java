package com.emrednmz.service;

import com.emrednmz.dto.GalleristCarRequest;
import com.emrednmz.dto.GalleristCarResponse;

public interface IGalleristCarService {
    GalleristCarResponse saveGalleristCar(GalleristCarRequest request);
}
