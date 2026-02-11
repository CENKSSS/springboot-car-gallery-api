package com.gallery.gallery.service;

import com.gallery.gallery.entity.Musteri;

import java.util.List;

public interface MusteriServisi {

    Musteri kaydet(Musteri musteri);

    List<Musteri> tumunuGetir();

    Musteri idIleGetir(Long id);
}
