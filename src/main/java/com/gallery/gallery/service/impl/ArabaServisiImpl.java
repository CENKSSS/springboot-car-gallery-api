package com.gallery.gallery.service.impl;

import com.gallery.gallery.entity.Araba;
import org.springframework.stereotype.Service;
import com.gallery.gallery.repository.ArabaRepository;
import com.gallery.gallery.service.ArabaServisi;

import java.util.List;

@Service
public class ArabaServisiImpl implements ArabaServisi {

    private final ArabaRepository arabaRepository;

    public ArabaServisiImpl(ArabaRepository arabaRepository) {
        this.arabaRepository = arabaRepository;
    }

    @Override
    public Araba kaydet(Araba araba) {
        return arabaRepository.save(araba);
    }

    @Override
    public List<Araba> tumunuGetir() {
        return arabaRepository.findAll();
    }

    @Override
    public Araba idIleGetir(Long id) {
        return arabaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Araba bulunamadi"));
    }
    @Override
    public List<Araba> stoktakiArabalar() {
        return arabaRepository.findBySatildiFalse();
    }

    @Override
    public List<Araba> satilanArabalar() {
        return arabaRepository.findBySatildiTrue();
    }

    @Override
    public void sil(Long id) {
        arabaRepository.deleteById(id);
    }

    @Override
    public Araba guncelle(Long id, Araba araba) {
        Araba mevcut = idIleGetir(id);

        mevcut.setMarka(araba.getMarka());
        mevcut.setModel(araba.getModel());
        mevcut.setYil(araba.getYil());
        mevcut.setFiyatUsd(araba.getFiyatUsd());
        mevcut.setPlaka(araba.getPlaka());

        return arabaRepository.save(mevcut);
    }

}
