package com.emrednmz.controller;

import com.emrednmz.dto.GalleristRequest;
import com.emrednmz.dto.GalleristResponse;

public interface IRestGalleristController {
    RootEntity<GalleristResponse> saveGallerist(GalleristRequest request);
}
