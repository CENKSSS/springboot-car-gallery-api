package com.gallery.gallery.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "galericiler")
public class Galerici {

    @OneToMany(mappedBy = "galerici", cascade = CascadeType.ALL)
    private List<Araba> arabalar;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ad;

    @Column(nullable = false)
    private String soyad;

    @ManyToOne
    @JoinColumn(name = "adres_id", nullable = false)
    private Adres adres;

    // === GETTER / SETTER ===

    public Long getId() {
        return id;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

    public Adres getAdres() {
        return adres;
    }

    public void setAdres(Adres adres) {
        this.adres = adres;
    }
}
