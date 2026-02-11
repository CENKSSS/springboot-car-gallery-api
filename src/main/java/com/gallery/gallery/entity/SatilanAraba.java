package com.gallery.gallery.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "satilan_arabalar")
public class SatilanAraba {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String plaka;
    private String marka;
    private String model;
    private Integer yil;

    private BigDecimal fiyatUsd;
    private BigDecimal fiyatTl;

    @ManyToOne
    @JoinColumn(name = "galerici_id", nullable = false)
    private Galerici galerici;

    @ManyToOne
    @JoinColumn(name = "musteri_id", nullable = false)
    private Musteri musteri;

    private LocalDateTime satisTarihi;

    // GETTER SETTER

    public Long getId() { return id; }

    public String getPlaka() { return plaka; }
    public void setPlaka(String plaka) { this.plaka = plaka; }

    public String getMarka() { return marka; }
    public void setMarka(String marka) { this.marka = marka; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Integer getYil() { return yil; }
    public void setYil(Integer yil) { this.yil = yil; }

    public BigDecimal getFiyatUsd() { return fiyatUsd; }
    public void setFiyatUsd(BigDecimal fiyatUsd) { this.fiyatUsd = fiyatUsd; }

    public BigDecimal getFiyatTl() { return fiyatTl; }
    public void setFiyatTl(BigDecimal fiyatTl) { this.fiyatTl = fiyatTl; }

    public Galerici getGalerici() { return galerici; }
    public void setGalerici(Galerici galerici) { this.galerici = galerici; }

    public Musteri getMusteri() { return musteri; }
    public void setMusteri(Musteri musteri) { this.musteri = musteri; }

    public LocalDateTime getSatisTarihi() { return satisTarihi; }
    public void setSatisTarihi(LocalDateTime satisTarihi) { this.satisTarihi = satisTarihi; }
}
