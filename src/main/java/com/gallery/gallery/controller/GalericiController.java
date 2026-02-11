package com.gallery.gallery.controller;

import com.gallery.gallery.entity.Galerici;
import org.springframework.web.bind.annotation.*;
import com.gallery.gallery.service.GalericiServisi;

import java.util.List;

@RestController
@RequestMapping("/galericiler")
public class GalericiController {

    private final GalericiServisi galericiServisi;

    public GalericiController(GalericiServisi galericiServisi) {
        this.galericiServisi = galericiServisi;
    }

    @PostMapping
    public Galerici kaydet(@RequestBody Galerici galerici) {
        return galericiServisi.kaydet(galerici);
    }

    @GetMapping
    public List<Galerici> tumunuGetir() {
        return galericiServisi.tumunuGetir();
    }

    @GetMapping("/{id}")
    public Galerici idIleGetir(@PathVariable Long id) {
        return galericiServisi.idIleGetir(id);
    }
}
