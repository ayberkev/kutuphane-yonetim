package com.beykent.kutuphane;

import com.beykent.kutuphane.entity.Kitap;
import com.beykent.kutuphane.entity.Uye;
import com.beykent.kutuphane.repository.KitapRepository;
import com.beykent.kutuphane.repository.UyeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Uygulama başladığında örnek verileri H2 veritabanına yükler.
 * CommandLineRunner: Spring Boot başlangıcında otomatik çalışır.
 */
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final KitapRepository kitapRepository;
    private final UyeRepository uyeRepository;

    @Override
    public void run(String... args) {

        // Örnek kitaplar
        kitapRepository.save(Kitap.builder()
                .ad("Clean Code").yazar("Robert C. Martin").isbn("9780132350884")
                .yayinYili(2008).kategori("Yazılım").stokAdedi(3).oduncVerildi(false).build());

        kitapRepository.save(Kitap.builder()
                .ad("Spring Boot in Action").yazar("Craig Walls").isbn("9781617292545")
                .yayinYili(2016).kategori("Java").stokAdedi(2).oduncVerildi(true).build());

        kitapRepository.save(Kitap.builder()
                .ad("Design Patterns").yazar("Gang of Four").isbn("9780201633610")
                .yayinYili(1994).kategori("Yazılım").stokAdedi(1).oduncVerildi(false).build());

        kitapRepository.save(Kitap.builder()
                .ad("Effective Java").yazar("Joshua Bloch").isbn("9780134685991")
                .yayinYili(2018).kategori("Java").stokAdedi(2).oduncVerildi(false).build());

        // Örnek üyeler
        uyeRepository.save(Uye.builder()
                .ad("Ahmet").soyad("Yılmaz").eposta("ahmet@example.com")
                .telefon("05321234567").aktif(true).build());

        uyeRepository.save(Uye.builder()
                .ad("Fatma").soyad("Demir").eposta("fatma@example.com")
                .telefon("05339876543").aktif(true).build());

        System.out.println(">>> Örnek veriler yüklendi. http://localhost:8080 adresini ziyaret edin.");
    }
}
