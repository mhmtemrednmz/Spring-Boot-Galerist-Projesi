package com.emrednmz.service;

import com.emrednmz.dto.SaledCarRequest;
import com.emrednmz.dto.SaledCarResponse;

public interface ISaledCarService {
    SaledCarResponse buyCar(SaledCarRequest request);
}
