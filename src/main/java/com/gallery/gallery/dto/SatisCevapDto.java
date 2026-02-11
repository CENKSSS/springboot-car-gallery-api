package com.gallery.gallery.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SatisCevapDto {

    private String mesaj;

    private String musteriAdSoyad;

    private String araba;

    private BigDecimal dolarFiyati;

    private BigDecimal dolarKuru;

    private BigDecimal odenenTutarTl;

    private BigDecimal kalanButce;

    private LocalDateTime satisTarihi;


    public String getMesaj() {
        return mesaj;
    }

    public void setMesaj(String mesaj) {
        this.mesaj = mesaj;
    }

    public String getMusteriAdSoyad() {
        return musteriAdSoyad;
    }

    public void setMusteriAdSoyad(String musteriAdSoyad) {
        this.musteriAdSoyad = musteriAdSoyad;
    }

    public String getAraba() {
        return araba;
    }

    public void setAraba(String araba) {
        this.araba = araba;
    }

    public BigDecimal getDolarFiyati() {
        return dolarFiyati;
    }

    public void setDolarFiyati(BigDecimal dolarFiyati) {
        this.dolarFiyati = dolarFiyati;
    }

    public BigDecimal getDolarKuru() {
        return dolarKuru;
    }

    public void setDolarKuru(BigDecimal dolarKuru) {
        this.dolarKuru = dolarKuru;
    }

    public BigDecimal getOdenenTutarTl() {
        return odenenTutarTl;
    }

    public void setOdenenTutarTl(BigDecimal odenenTutarTl) {
        this.odenenTutarTl = odenenTutarTl;
    }

    public BigDecimal getKalanButce() {
        return kalanButce;
    }

    public void setKalanButce(BigDecimal kalanButce) {
        this.kalanButce = kalanButce;
    }

    public LocalDateTime getSatisTarihi() {
        return satisTarihi;
    }

    public void setSatisTarihi(LocalDateTime satisTarihi) {
        this.satisTarihi = satisTarihi;
    }
}
