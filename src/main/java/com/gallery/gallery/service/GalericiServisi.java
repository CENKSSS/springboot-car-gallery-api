package com.gallery.gallery.service;

import com.gallery.gallery.entity.Galerici;

import java.util.List;

public interface GalericiServisi {

    Galerici kaydet(Galerici galerici);

    List<Galerici> tumunuGetir();

    Galerici idIleGetir(Long id);
}
