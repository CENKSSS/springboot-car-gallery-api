package com.gallery.gallery.controller;

import com.gallery.gallery.entity.Musteri;
import org.springframework.web.bind.annotation.*;
import com.gallery.gallery.service.MusteriServisi;

import java.util.List;

@RestController
@RequestMapping("/musteriler")
public class MusteriController {

    private final MusteriServisi musteriServisi;

    public MusteriController(MusteriServisi musteriServisi) {
        this.musteriServisi = musteriServisi;
    }

    @PostMapping
    public Musteri kaydet(@RequestBody Musteri musteri) {
        return musteriServisi.kaydet(musteri);
    }

    @GetMapping
    public List<Musteri> tumunuGetir() {
        return musteriServisi.tumunuGetir();
    }

    @GetMapping("/{id}")
    public Musteri idIleGetir(@PathVariable Long id) {
        return musteriServisi.idIleGetir(id);
    }
}
