package com.beykent.kutuphane.service;

import com.beykent.kutuphane.entity.Uye;
import com.beykent.kutuphane.repository.UyeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * SERVICE katmanı — Üye iş mantığı
 */
@Service
@RequiredArgsConstructor
public class UyeService {

    private final UyeRepository uyeRepository;

    public List<Uye> tumUyeleriGetir() {
        return uyeRepository.findAll();
    }

    public Optional<Uye> idIleGetir(Long id) {
        return uyeRepository.findById(id);
    }

    @Transactional
    public Uye kaydet(Uye uye) {
        // E-posta daha önce kayıtlı mı kontrol et (güncelleme değilse)
        if (uye.getId() == null && uyeRepository.existsByEposta(uye.getEposta())) {
            throw new IllegalArgumentException("Bu e-posta adresi zaten kayıtlı: " + uye.getEposta());
        }
        return uyeRepository.save(uye);
    }

    @Transactional
    public void sil(Long id) {
        uyeRepository.deleteById(id);
    }

    public long toplamUyeSayisi() {
        return uyeRepository.count();
    }
}
