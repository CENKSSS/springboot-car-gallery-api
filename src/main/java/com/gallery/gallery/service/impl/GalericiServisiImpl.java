package com.gallery.gallery.service.impl;

import com.gallery.gallery.entity.Galerici;
import org.springframework.stereotype.Service;
import com.gallery.gallery.repository.GalericiRepository;
import com.gallery.gallery.service.GalericiServisi;

import java.util.List;

@Service
public class GalericiServisiImpl implements GalericiServisi {

    private final GalericiRepository galericiRepository;

    public GalericiServisiImpl(GalericiRepository galericiRepository) {
        this.galericiRepository = galericiRepository;
    }

    @Override
    public Galerici kaydet(Galerici galerici) {
        return galericiRepository.save(galerici);
    }

    @Override
    public List<Galerici> tumunuGetir() {
        return galericiRepository.findAll();
    }

    @Override
    public Galerici idIleGetir(Long id) {
        return galericiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Galerici bulunamadi"));
    }
}
