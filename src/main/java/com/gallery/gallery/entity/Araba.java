package com.gallery.gallery.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "arabalar")
public class Araba {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String plaka;

    @Column(nullable = false)
    private String marka;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private Integer yil;

    @Column(nullable = false)
    private BigDecimal fiyatUsd;

    @Column(nullable = false)
    private boolean satildi = false;

    @ManyToOne
    @JoinColumn(name = "galerici_id", nullable = false)
    private Galerici galerici;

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

    public boolean isSatildi() { return satildi; }
    public void setSatildi(boolean satildi) { this.satildi = satildi; }

    public Galerici getGalerici() { return galerici; }
    public void setGalerici(Galerici galerici) { this.galerici = galerici; }
}
