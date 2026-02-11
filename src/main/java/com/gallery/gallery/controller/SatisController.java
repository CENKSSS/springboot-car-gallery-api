package com.gallery.gallery.controller;

import com.gallery.gallery.dto.SatisCevapDto;
import com.gallery.gallery.dto.SatisIstekDto;
import org.springframework.web.bind.annotation.*;
import com.gallery.gallery.service.SatisServisi;

@RestController
@RequestMapping("/api/satis")
public class SatisController {

    private final SatisServisi satisServisi;

    public SatisController(SatisServisi satisServisi) {
        this.satisServisi = satisServisi;
    }

    @PostMapping
    public SatisCevapDto satisYap(@RequestBody SatisIstekDto istek) {
        return satisServisi.satisYap(istek);
    }
}
