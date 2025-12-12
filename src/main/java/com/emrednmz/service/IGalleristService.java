package com.emrednmz.service;

import com.emrednmz.dto.GalleristRequest;
import com.emrednmz.dto.GalleristResponse;

public interface IGalleristService {
    GalleristResponse saveGallerist(GalleristRequest request);
}
