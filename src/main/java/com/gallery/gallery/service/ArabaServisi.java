package com.gallery.gallery.service;

import com.gallery.gallery.entity.Araba;

import java.util.List;

public interface ArabaServisi {

    Araba kaydet(Araba araba);

    List<Araba> tumunuGetir();

    Araba idIleGetir(Long id);
    List<Araba> stoktakiArabalar();
    List<Araba> satilanArabalar();
    void sil(Long id);
    Araba guncelle(Long id, Araba araba);

}
