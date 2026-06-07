package com.beykent.kutuphane.repository;

import com.beykent.kutuphane.entity.Uye;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * REPOSITORY katmanı — Üye veritabanı erişim arayüzü
 */
@Repository
public interface UyeRepository extends JpaRepository<Uye, Long> {

    Optional<Uye> findByEposta(String eposta);

    List<Uye> findByAktif(boolean aktif);

    boolean existsByEposta(String eposta);
}
