package com.gallery.gallery.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "adresler")
public class Adres {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String sehir;

    @Column(nullable = false)
    private String ilce;

    @Column(nullable = false)
    private String mahalle;

    @Column(nullable = false)
    private String sokak;

    // === GETTER / SETTER ===

    public Long getId() {
        return id;
    }

    public String getSehir() {
        return sehir;
    }

    public void setSehir(String sehir) {
        this.sehir = sehir;
    }

    public String getIlce() {
        return ilce;
    }

    public void setIlce(String ilce) {
        this.ilce = ilce;
    }

    public String getMahalle() {
        return mahalle;
    }

    public void setMahalle(String mahalle) {
        this.mahalle = mahalle;
    }

    public String getSokak() {
        return sokak;
    }

    public void setSokak(String sokak) {
        this.sokak = sokak;
    }
}
