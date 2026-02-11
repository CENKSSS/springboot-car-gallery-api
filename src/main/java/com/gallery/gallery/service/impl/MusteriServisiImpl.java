package com.gallery.gallery.service.impl;

import com.gallery.gallery.entity.Musteri;
import org.springframework.stereotype.Service;
import com.gallery.gallery.repository.MusteriRepository;
import com.gallery.gallery.service.MusteriServisi;

import java.util.List;

@Service
public class MusteriServisiImpl implements MusteriServisi {

    private final MusteriRepository musteriRepository;

    public MusteriServisiImpl(MusteriRepository musteriRepository) {
        this.musteriRepository = musteriRepository;
    }

    @Override
    public Musteri kaydet(Musteri musteri) {
        return musteriRepository.save(musteri);
    }

    @Override
    public List<Musteri> tumunuGetir() {
        return musteriRepository.findAll();
    }

    @Override
    public Musteri idIleGetir(Long id) {
        return musteriRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Musteri bulunamadi"));
    }
}
