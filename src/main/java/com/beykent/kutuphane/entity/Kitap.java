package com.beykent.kutuphane.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

/**
 * MODEL katmanı — Kitap varlığı (Entity)
 *
 * @Entity   : Bu sınıfın veritabanı tablosuna karşılık geldiğini belirtir
 * @Table    : Tablo adını özelleştirir
 * @Data     : Lombok — getter, setter, toString, equals, hashCode otomatik üretir
 */
@Entity
@Table(name = "kitaplar")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Kitap {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Kitap adı boş bırakılamaz")
    @Size(min = 2, max = 200, message = "Kitap adı 2-200 karakter arasında olmalıdır")
    @Column(nullable = false)
    private String ad;

    @NotBlank(message = "Yazar adı boş bırakılamaz")
    @Column(nullable = false)
    private String yazar;

    @NotBlank(message = "ISBN boş bırakılamaz")
    @Column(unique = true, nullable = false, length = 13)
    private String isbn;

    @Min(value = 1000, message = "Geçerli bir yayın yılı giriniz")
    @Max(value = 2030, message = "Geçerli bir yayın yılı giriniz")
    private int yayinYili;

    @NotBlank(message = "Kategori boş bırakılamaz")
    private String kategori;

    @Min(value = 0, message = "Stok negatif olamaz")
    @Column(columnDefinition = "int default 1")
    private int stokAdedi;

    // Kitap ödünç verilmiş mi?
    @Column(columnDefinition = "boolean default false")
    private boolean oduncVerildi;
}
