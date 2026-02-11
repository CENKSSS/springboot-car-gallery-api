package com.gallery.gallery.repository;

import com.gallery.gallery.entity.Araba;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArabaRepository extends JpaRepository<Araba, Long> {

    List<Araba> findBySatildiFalse();

    List<Araba> findBySatildiTrue();
}
