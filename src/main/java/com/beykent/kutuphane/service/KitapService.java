package com.beykent.kutuphane.service;

import com.beykent.kutuphane.entity.Kitap;
import com.beykent.kutuphane.repository.KitapRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * SERVICE katmanı — İş mantığı (Business Logic)
 *
 * @Service          : Spring'e bu sınıfın bir Service bileşeni olduğunu bildirir
 * @RequiredArgsConstructor : Lombok — final alanlar için constructor üretir (Constructor DI)
 * @Transactional    : Veri değiştiren metotlarda ACID garantisi sağlar
 *
 * Dependency Injection örneği:
 *   KitapRepository, @RequiredArgsConstructor tarafından otomatik enjekte edilir.
 *   Bu sayede KitapService, KitapRepository'yi new() ile oluşturmak zorunda kalmaz.
 */
@Service
@RequiredArgsConstructor
public class KitapService {

    // Constructor Injection — @Autowired yerine tercih edilen yöntem
    private final KitapRepository kitapRepository;

    /** Tüm kitapları listele */
    public List<Kitap> tumKitaplariGetir() {
        return kitapRepository.findAll();
    }

    /** ID'ye göre kitap bul */
    public Optional<Kitap> idIleGetir(Long id) {
        return kitapRepository.findById(id);
    }

    /** Yeni kitap ekle veya mevcut kitabı güncelle */
    @Transactional
    public Kitap kaydet(Kitap kitap) {
        return kitapRepository.save(kitap);
    }

    /** Kitap sil */
    @Transactional
    public void sil(Long id) {
        kitapRepository.deleteById(id);
    }

    /** Ad veya yazara göre arama */
    public List<Kitap> ara(String kelime) {
        if (kelime == null || kelime.isBlank()) {
            return kitapRepository.findAll();
        }
        return kitapRepository.aramaYap(kelime.trim());
    }

    /** Kategoriye göre filtrele */
    public List<Kitap> kategoriyeGoreFiltrele(String kategori) {
        return kitapRepository.findByKategori(kategori);
    }

    /** Ödünç verilmiş kitap sayısı */
    public long oduncVerilenSayisi() {
        return kitapRepository.countByOduncVerildi(true);
    }

    /** Toplam kitap sayısı */
    public long toplamKitapSayisi() {
        return kitapRepository.count();
    }
}
