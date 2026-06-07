package com.beykent.kutuphane.repository;

import com.beykent.kutuphane.entity.Kitap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * REPOSITORY katmanı — Kitap veritabanı erişim arayüzü
 *
 * JpaRepository<Kitap, Long> : CRUD operasyonlarını (save, findById, findAll,
 * deleteById vb.) otomatik sağlar. Ek sorgular method isimlendirme
 * kuralı (Derived Query) veya @Query anotasyonu ile tanımlanır.
 */
@Repository
public interface KitapRepository extends JpaRepository<Kitap, Long> {

    // Derived Query — Spring Data adı parse ederek SQL üretir
    List<Kitap> findByYazarContainingIgnoreCase(String yazar);

    List<Kitap> findByKategori(String kategori);

    Optional<Kitap> findByIsbn(String isbn);

    // JPQL ile özel sorgu
    @Query("SELECT k FROM Kitap k WHERE LOWER(k.ad) LIKE LOWER(CONCAT('%', :arama, '%')) " +
           "OR LOWER(k.yazar) LIKE LOWER(CONCAT('%', :arama, '%'))")
    List<Kitap> aramaYap(@Param("arama") String arama);

    long countByOduncVerildi(boolean oduncVerildi);
}
