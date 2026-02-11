package com.gallery.gallery.service.impl;

import org.springframework.stereotype.Service;
import com.gallery.gallery.service.MerkezBankasiServisi;

import java.math.BigDecimal;

@Service
public class MerkezBankasiServisiImpl implements MerkezBankasiServisi {

    @Override
    public BigDecimal dolarKuruGetir() {
        // Şimdilik sabit
        return new BigDecimal("45");
    }
}
