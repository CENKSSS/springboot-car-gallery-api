package com.gallery.gallery.service;

import com.gallery.gallery.dto.SatisCevapDto;
import com.gallery.gallery.dto.SatisIstekDto;

public interface SatisServisi {

    SatisCevapDto satisYap(SatisIstekDto istek);
}
