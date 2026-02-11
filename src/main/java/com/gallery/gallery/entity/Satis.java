package com.gallery.gallery.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "satislar")
public class Satis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "musteri_id", nullable = false)
    private Musteri musteri;

    @ManyToOne
    @JoinColumn(name = "araba_id", nullable = false)
    private Araba araba;

    @Column(nullable = false)
    private BigDecimal dolarFiyati;

    @Column(nullable = false)
    private BigDecimal tlFiyati;

    @Column(nullable = false)
    private BigDecimal dolarKuru;

    @Column(nullable = false)
    private LocalDateTime satisTarihi;

    // === GETTER / SETTER ===

    public Long getId() {
        return id;
    }

    public Musteri getMusteri() {
        return musteri;
    }

    public void setMusteri(Musteri musteri) {
        this.musteri = musteri;
    }

    public Araba getAraba() {
        return araba;
    }

    public void setAraba(Araba araba) {
        this.araba = araba;
    }

    public BigDecimal getDolarFiyati() {
        return dolarFiyati;
    }

    public void setDolarFiyati(BigDecimal dolarFiyati) {
        this.dolarFiyati = dolarFiyati;
    }

    public BigDecimal getTlFiyati() {
        return tlFiyati;
    }

    public void setTlFiyati(BigDecimal tlFiyati) {
        this.tlFiyati = tlFiyati;
    }

    public BigDecimal getDolarKuru() {
        return dolarKuru;
    }

    public void setDolarKuru(BigDecimal dolarKuru) {
        this.dolarKuru = dolarKuru;
    }

    public LocalDateTime getSatisTarihi() {
        return satisTarihi;
    }

    public void setSatisTarihi(LocalDateTime satisTarihi) {
        this.satisTarihi = satisTarihi;
    }
}
