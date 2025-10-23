package com.service;

import org.springframework.stereotype.Service;

@Service
public class AddService {
    public String con(String x, String y) {
        return x.concat(y);
    }
}
