package com.gallery.gallery.service.impl;

import com.gallery.gallery.dto.SatisIstekDto;
import com.gallery.gallery.dto.SatisCevapDto;
import com.gallery.gallery.entity.Araba;
import com.gallery.gallery.entity.Musteri;
import com.gallery.gallery.entity.SatilanAraba;
import com.gallery.gallery.exception.IsKuraliException;
import org.springframework.stereotype.Service;
import com.gallery.gallery.repository.ArabaRepository;
import com.gallery.gallery.repository.MusteriRepository;
import com.gallery.gallery.repository.SatilanArabaRepository;
import com.gallery.gallery.service.MerkezBankasiServisi;
import com.gallery.gallery.service.SatisServisi;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class SatisServisiImpl implements SatisServisi {

    private final MusteriRepository musteriRepository;
    private final ArabaRepository arabaRepository;
    private final SatilanArabaRepository satilanArabaRepository;
    private final MerkezBankasiServisi merkezBankasiServisi;

    public SatisServisiImpl(MusteriRepository musteriRepository,
                            ArabaRepository arabaRepository,
                            SatilanArabaRepository satilanArabaRepository,
                            MerkezBankasiServisi merkezBankasiServisi) {
        this.musteriRepository = musteriRepository;
        this.arabaRepository = arabaRepository;
        this.satilanArabaRepository = satilanArabaRepository;
        this.merkezBankasiServisi = merkezBankasiServisi;
    }

    @Override
    public SatisCevapDto satisYap(SatisIstekDto istek) {

        Musteri musteri = musteriRepository.findById(istek.getMusteriId())
                .orElseThrow(() -> new IsKuraliException("Müşteri bulunamadı."));

        Araba araba = arabaRepository.findById(istek.getArabaId())
                .orElseThrow(() -> new IsKuraliException("Araba bulunamadı."));

        if (araba.isSatildi()) {
            throw new IsKuraliException("Bu araba zaten satılmış.");
        }

        // USD → TL çevir
        BigDecimal kur = merkezBankasiServisi.dolarKuruGetir();
        BigDecimal arabaFiyatTl = araba.getFiyatUsd().multiply(kur);

        if (musteri.getButce().compareTo(arabaFiyatTl) < 0) {
            throw new IsKuraliException("Müşterinin bütçesi yeterli değil.");
        }

        // bütçeden düş
        BigDecimal yeniButce = musteri.getButce().subtract(arabaFiyatTl);
        musteri.setButce(yeniButce);

        // arabayı satıldı yap
        araba.setSatildi(true);

        // satış kaydı oluştur
        SatilanAraba satilanAraba = new SatilanAraba();
        satilanAraba.setMusteri(musteri);
        satilanAraba.setMarka(araba.getMarka());
        satilanAraba.setModel(araba.getModel());
        satilanAraba.setPlaka(araba.getPlaka());
        satilanAraba.setFiyatUsd(araba.getFiyatUsd());
        satilanAraba.setSatisTarihi(LocalDateTime.now());
        satilanAraba.setGalerici(araba.getGalerici());

        musteriRepository.save(musteri);
        arabaRepository.save(araba);
        satilanArabaRepository.save(satilanAraba);

        // DTO response
        SatisCevapDto cevap = new SatisCevapDto();
        cevap.setMesaj("Satış başarılı.");
        cevap.setKalanButce(yeniButce);
        cevap.setAraba(araba.getMarka() + " " + araba.getModel());

        return cevap;
    }
}
