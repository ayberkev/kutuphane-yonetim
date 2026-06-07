package com.beykent.kutuphane.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

/**
 * MODEL katmanı — Üye varlığı (Entity)
 * İkinci Entity olarak projenin "en az 2 farklı varlık" koşulunu karşılar.
 */
@Entity
@Table(name = "uyeler")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Uye {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ad boş bırakılamaz")
    private String ad;

    @NotBlank(message = "Soyad boş bırakılamaz")
    private String soyad;

    @Email(message = "Geçerli bir e-posta adresi giriniz")
    @NotBlank(message = "E-posta boş bırakılamaz")
    @Column(unique = true, nullable = false)
    private String eposta;

    @NotBlank(message = "Telefon boş bırakılamaz")
    @Pattern(regexp = "^[0-9]{10,11}$", message = "Telefon numarası 10-11 haneli olmalıdır")
    private String telefon;

    @Column(columnDefinition = "boolean default true")
    private boolean aktif = true;

    // Tam adı döndüren yardımcı metot
    public String getAdSoyad() {
        return ad + " " + soyad;
    }
}
