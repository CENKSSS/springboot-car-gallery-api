package com.gallery.gallery.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "musteriler")
public class Musteri {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ad;

    @Column(nullable = false)
    private String soyad;

    @Column(nullable = false)
    private BigDecimal butce;


    // === GETTER / SETTER ===

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public BigDecimal getButce() {
        return butce;
    }

    public void setButce(BigDecimal butce) {
        this.butce = butce;
    }

}
