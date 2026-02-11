package com.gallery.gallery.controller;

import com.gallery.gallery.entity.Araba;
import org.springframework.web.bind.annotation.*;
import com.gallery.gallery.service.ArabaServisi;

import java.util.List;

@RestController
@RequestMapping("/api/arabalar")
public class ArabaController {

    private final ArabaServisi arabaServisi;

    public ArabaController(ArabaServisi arabaServisi) {
        this.arabaServisi = arabaServisi;
    }

    // Yeni araba ekle
    @PostMapping
    public Araba kaydet(@RequestBody Araba araba) {
        return arabaServisi.kaydet(araba);
    }

    // Tüm arabalar
    @GetMapping
    public List<Araba> tumunuGetir() {
        return arabaServisi.tumunuGetir();
    }

    // ID ile araba getir
    @GetMapping("/{id}")
    public Araba idIleGetir(@PathVariable Long id) {
        return arabaServisi.idIleGetir(id);
    }

    // Sadece stoktaki arabalar
    @GetMapping("/stok")
    public List<Araba> stoktakiler() {
        return arabaServisi.stoktakiArabalar();
    }

    // Satılmış arabalar
    @GetMapping("/satilan")
    public List<Araba> satilanlar() {
        return arabaServisi.satilanArabalar();
    }

    // Araba sil
    @DeleteMapping("/{id}")
    public String sil(@PathVariable Long id) {
        arabaServisi.sil(id);
        return "Araba silindi.";
    }

    // Güncelle
    @PutMapping("/{id}")
    public Araba guncelle(@PathVariable Long id, @RequestBody Araba araba) {
        return arabaServisi.guncelle(id, araba);
    }
}
